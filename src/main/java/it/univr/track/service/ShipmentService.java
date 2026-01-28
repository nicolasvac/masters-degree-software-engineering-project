package it.univr.track.service;

import it.univr.track.entity.Customer;
import it.univr.track.entity.Device;
import it.univr.track.entity.Product;
import it.univr.track.entity.Shipment;
import it.univr.track.entity.ShipmentProduct;
import it.univr.track.entity.enumeration.ShipmentStatus;
import it.univr.track.exception.*;
import it.univr.track.repository.CustomerRepository;
import it.univr.track.repository.ProductRepository;
import it.univr.track.repository.ShipmentProductRepository;
import it.univr.track.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;
    
    @Autowired
    private DeviceMockService deviceMockService;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private ShipmentProductRepository shipmentProductRepository;

    public Shipment createShipment(String destinationAddress) {
        Shipment shipment = new Shipment(destinationAddress);
        return shipmentRepository.save(shipment);
    }
    
    public Shipment createShipment(Long customerId, String destinationAddress, LocalDate scheduledDate, 
                                   String notes, Map<Long, Integer> productQuantities) {
        // Verifica che il cliente esista
        Customer customer = customerRepository.findById(customerId)
            .orElseThrow(() -> new CustomerNotFoundException(customerId));
        
        // Crea la spedizione
        Shipment shipment = new Shipment(customer, destinationAddress, scheduledDate, notes);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        shipment = shipmentRepository.save(shipment);
        
        // Aggiungi i prodotti con le relative quantità
        if (productQuantities != null && !productQuantities.isEmpty()) {
            for (Map.Entry<Long, Integer> entry : productQuantities.entrySet()) {
                Long productId = entry.getKey();
                Integer quantity = entry.getValue();
                
                // Verifica che il prodotto esista
                Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new ProductNotFoundException(productId));
                
                // Verifica che la quantità sia valida
                if (quantity == null || quantity <= 0) {
                    throw new InvalidDataException("Quantità non valida per il prodotto con id: " + productId);
                }
                
                // Crea l'associazione prodotto-spedizione
                ShipmentProduct shipmentProduct = new ShipmentProduct(shipment, product, quantity);
                shipmentProductRepository.save(shipmentProduct);
            }
        }
        
        return shipment;
    }

    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }
    
    public List<Shipment> getFilteredShipments(LocalDate startDate, LocalDate endDate, 
                                               Boolean trackingActive, Long deviceId,
                                               String customerName, String productSearch) {
        return shipmentRepository.findFilteredShipments(
            startDate, endDate, trackingActive, deviceId, customerName, productSearch
        );
    }

    public Optional<Shipment> getShipmentById(Long id) {
        return shipmentRepository.findById(id);
    }
    
    public Optional<Shipment> getShipmentByIdWithProducts(Long id) {
        return shipmentRepository.findByIdWithProducts(id);
    }

    public Shipment updateShipment(Long id, String destinationAddress) {
        Optional<Shipment> optionalShipment = shipmentRepository.findById(id);
        if (optionalShipment.isPresent()) {
            Shipment shipment = optionalShipment.get();
            shipment.setDestinationAddress(destinationAddress);
            return shipmentRepository.save(shipment);
        }
        throw new ShipmentNotFoundException(id);
    }

    public void deleteShipment(Long id) {
        Optional<Shipment> optionalShipment = shipmentRepository.findById(id);
        if (optionalShipment.isPresent()) {
            Shipment shipment = optionalShipment.get();
            
            // Dealloca tutti i device associati prima di eliminare la spedizione
            if (shipment.getDevices() != null && !shipment.getDevices().isEmpty()) {
                // Crea una copia della lista per evitare ConcurrentModificationException
                List<Device> devicesToDeallocate = new ArrayList<>(shipment.getDevices());
                for (Device device : devicesToDeallocate) {
                    device.setShipment(null);
                    deviceMockService.saveDevice(device);
                }
            }
            
            shipmentRepository.deleteById(id);
        } else {
            throw new ShipmentNotFoundException(id);
        }
    }


    public Shipment allocateDevice(Long shipmentId, Long deviceId) {
        Optional<Shipment> optionalShipment = shipmentRepository.findById(shipmentId);
        if (optionalShipment.isPresent()) {
            Shipment shipment = optionalShipment.get();
            
            // Se la spedizione ha già un device associato, deallocarlo prima (sostituzione)
            if (shipment.getDevice() != null) {
                Device oldDevice = shipment.getDevice();
                // Rimuovi l'associazione dal device vecchio e riportalo a READY
                oldDevice.setShipment(null);
                oldDevice.setStatus(it.univr.track.entity.enumeration.DeviceStatus.READY);
                deviceMockService.saveDevice(oldDevice);
                // Rimuovi il device dalla lista della spedizione
                shipment.getDevices().removeIf(d -> d.getId().equals(oldDevice.getId()));
            }
            
            // Mock: verifica che il device esista (simulato)
            Device device = deviceMockService.getDeviceById(deviceId);
            if (device == null) {
                throw new DeviceNotFoundException(deviceId);
            }
            
            // Verifica che il device non sia già associato a un'altra spedizione
            if (device.getShipment() != null && !device.getShipment().getId().equals(shipmentId)) {
                throw new DeviceAlreadyAllocatedException(deviceId, device.getShipment().getId());
            }
            
            // Verifica che il device sia disponibile (stato READY)
            if (device.getStatus() != it.univr.track.entity.enumeration.DeviceStatus.READY) {
                throw new DeviceNotAvailableException(deviceId, device.getStatus());
            }
            
            // Associa il device alla spedizione
            device.setShipment(shipment);
            device.setStatus(it.univr.track.entity.enumeration.DeviceStatus.IN_USE);
            if (!shipment.getDevices().contains(device)) {
                shipment.getDevices().add(device);
            }
            
            // Attiva automaticamente il tracking
            shipment.setTrackingActive(true);
            
            // Salva anche il device per persistire la relazione
            deviceMockService.saveDevice(device);
            
            return shipmentRepository.save(shipment);
        }
        throw new ShipmentNotFoundException(shipmentId);
    }

    public Shipment deallocateDevice(Long shipmentId, Long deviceId) {
        Optional<Shipment> optionalShipment = shipmentRepository.findById(shipmentId);
        if (optionalShipment.isPresent()) {
            Shipment shipment = optionalShipment.get();
            
            Device device = deviceMockService.getDeviceById(deviceId);
            if (device == null) {
                throw new DeviceNotFoundException(deviceId);
            }
            
            // Verifica che il device sia effettivamente associato a questa spedizione
            if (device.getShipment() == null || !device.getShipment().getId().equals(shipmentId)) {
                throw new DeviceNotAllocatedToShipmentException(deviceId, shipmentId);
            }
            
            // Rimuovi l'associazione dal device e riportalo a READY
            device.setShipment(null);
            device.setStatus(it.univr.track.entity.enumeration.DeviceStatus.READY);
            
            // Rimuovi il device dalla lista della spedizione
            shipment.getDevices().removeIf(d -> d.getId().equals(deviceId));
            
            // Disattiva automaticamente il tracking quando viene rimosso il device
            shipment.setTrackingActive(false);
            
            // Salva il device per persistire la modifica (rimuove il riferimento alla spedizione)
            deviceMockService.saveDevice(device);
            
            // Salva la spedizione per aggiornare la lista dei device
            return shipmentRepository.save(shipment);
        }
        throw new ShipmentNotFoundException(shipmentId);
    }
    
    public Shipment markAsDelivered(Long shipmentId) {
        Optional<Shipment> optionalShipment = shipmentRepository.findById(shipmentId);
        if (optionalShipment.isPresent()) {
            Shipment shipment = optionalShipment.get();
            
            // Verifica che la spedizione non sia già consegnata
            if (shipment.getStatus() == ShipmentStatus.DELIVERED) {
                throw new ShipmentAlreadyDeliveredException(shipmentId);
            }
            
            // Cambia lo stato a consegnata
            shipment.setStatus(ShipmentStatus.DELIVERED);
            shipment.setDeliveryDate(LocalDate.now());
            
            // Disattiva il tracking
            shipment.setTrackingActive(false);
            
            // Se c'è un device associato, decommissionalo
            if (shipment.getDevice() != null) {
                Device device = shipment.getDevice();
                device.setShipment(null);
                device.setStatus(it.univr.track.entity.enumeration.DeviceStatus.READY);
                deviceMockService.saveDevice(device);
                shipment.getDevices().clear();
            }
            
            return shipmentRepository.save(shipment);
        }
        throw new ShipmentNotFoundException(shipmentId);
    }
}

