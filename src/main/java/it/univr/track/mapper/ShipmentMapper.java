package it.univr.track.mapper;

import it.univr.track.dto.*;
import it.univr.track.entity.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ShipmentMapper {

    public ShipmentResponseDTO toDTO(Shipment shipment) {
        if (shipment == null) {
            return null;
        }

        ShipmentResponseDTO dto = new ShipmentResponseDTO();
        dto.setId(shipment.getId());
        dto.setDestinationAddress(shipment.getDestinationAddress());
        dto.setTrackingActive(shipment.getTrackingActive());
        dto.setCustomer(toCustomerDTO(shipment.getCustomer()));
        dto.setScheduledDate(shipment.getScheduledDate());
        dto.setDeliveryDate(shipment.getDeliveryDate());
        dto.setNotes(shipment.getNotes());
        dto.setStatus(shipment.getStatus());
        dto.setCreatedAt(shipment.getCreatedAt());
        dto.setUpdatedAt(shipment.getUpdatedAt());
        
        // Mappa i prodotti
        if (shipment.getShipmentProducts() != null) {
            List<ShipmentProductDTO> shipmentProductDTOs = shipment.getShipmentProducts().stream()
                .map(this::toShipmentProductDTO)
                .collect(Collectors.toList());
            dto.setShipmentProducts(shipmentProductDTOs);
        } else {
            dto.setShipmentProducts(new ArrayList<>());
        }
        
        // Mappa il device (massimo uno)
        Device device = shipment.getDevice();
        if (device != null) {
            dto.setDevice(toDeviceDTO(device));
        }
        
        return dto;
    }

    public List<ShipmentResponseDTO> toDTOList(List<Shipment> shipments) {
        if (shipments == null) {
            return new ArrayList<>();
        }
        return shipments.stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    private CustomerDTO toCustomerDTO(Customer customer) {
        if (customer == null) {
            return null;
        }
        return new CustomerDTO(
            customer.getId(),
            customer.getName(),
            customer.getAddress(),
            customer.getCity(),
            customer.getTelephoneNumber(),
            customer.getEmail()
        );
    }

    private ProductDTO toProductDTO(Product product) {
        if (product == null) {
            return null;
        }
        return new ProductDTO(
            product.getId(),
            product.getCode(),
            product.getName(),
            product.getDescription()
        );
    }

    private ShipmentProductDTO toShipmentProductDTO(ShipmentProduct shipmentProduct) {
        if (shipmentProduct == null) {
            return null;
        }
        return new ShipmentProductDTO(
            toProductDTO(shipmentProduct.getProduct()),
            shipmentProduct.getQuantity()
        );
    }

    private DeviceDTO toDeviceDTO(Device device) {
        if (device == null) {
            return null;
        }
        return new DeviceDTO(
            device.getId(),
            device.getStatus()
        );
    }
}
