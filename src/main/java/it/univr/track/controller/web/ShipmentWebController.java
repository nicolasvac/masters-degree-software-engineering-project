package it.univr.track.controller.web;

import it.univr.track.entity.Customer;
import it.univr.track.entity.Device;
import it.univr.track.entity.Product;
import it.univr.track.entity.Shipment;
import it.univr.track.repository.CustomerRepository;
import it.univr.track.repository.DeviceRepository;
import it.univr.track.repository.ProductRepository;
import it.univr.track.service.DeviceMockService;
import it.univr.track.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/web")
public class ShipmentWebController {

    @Autowired
    private ShipmentService shipmentService;
    
    @Autowired
    private DeviceMockService deviceMockService;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private DeviceRepository deviceRepository;

    // Crea nuova spedizione - GET
    @GetMapping("/newShipment")
    public String newShipmentForm(Model model) {
        model.addAttribute("shipment", new Shipment());
        List<Customer> customers = customerRepository.findAll();
        List<Product> products = productRepository.findAll();
        model.addAttribute("customers", customers);
        model.addAttribute("products", products);
        return "newShipment";
    }

    // Crea nuova spedizione - POST
    @PostMapping("/newShipment")
    public String createShipment(@RequestParam Long customerId,
                                 @RequestParam String destinationAddress,
                                 @RequestParam String scheduledDate,
                                 @RequestParam(required = false) String notes,
                                 @RequestParam(required = false) List<Long> productIds,
                                 @RequestParam(required = false) List<Integer> quantities,
                                 RedirectAttributes redirectAttributes) {
        try {
            // Valida i parametri
            if (customerId == null) {
                redirectAttributes.addFlashAttribute("error", "Cliente è obbligatorio");
                return "redirect:/web/newShipment";
            }
            
            if (destinationAddress == null || destinationAddress.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Indirizzo di destinazione è obbligatorio");
                return "redirect:/web/newShipment";
            }
            
            if (scheduledDate == null || scheduledDate.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Data prevista è obbligatoria");
                return "redirect:/web/newShipment";
            }
            
            LocalDate scheduled;
            try {
                scheduled = LocalDate.parse(scheduledDate);
            } catch (DateTimeParseException e) {
                redirectAttributes.addFlashAttribute("error", "Formato data non valido. Utilizzare il formato YYYY-MM-DD (es: 2026-01-28)");
                return "redirect:/web/newShipment";
            }
            
            if (scheduled.isBefore(LocalDate.now())) {
                redirectAttributes.addFlashAttribute("error", "La data prevista non può essere nel passato");
                return "redirect:/web/newShipment";
            }
            
            // Crea la mappa prodotti-quantità
            Map<Long, Integer> productQuantities = new HashMap<>();
            if (productIds != null && quantities != null) {
                if (productIds.size() != quantities.size()) {
                    redirectAttributes.addFlashAttribute("error", "Numero di prodotti e quantità non corrispondono");
                    return "redirect:/web/newShipment";
                }
                
                for (int i = 0; i < productIds.size(); i++) {
                    Long productId = productIds.get(i);
                    Integer quantity = quantities.get(i);
                    if (productId != null && quantity != null && quantity > 0) {
                        productQuantities.put(productId, quantity);
                    }
                }
            }
            
            if (productQuantities.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Almeno un prodotto con quantità è obbligatorio");
                return "redirect:/web/newShipment";
            }
            
            Shipment shipment = shipmentService.createShipment(customerId, destinationAddress, scheduled, notes, productQuantities);
            redirectAttributes.addFlashAttribute("success", "Spedizione creata con successo. ID: " + shipment.getId());
            return "redirect:/web/shipments";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Errore nella creazione della spedizione: " + e.getMessage());
            return "redirect:/web/newShipment";
        }
    }

    // Lista spedizioni
    @GetMapping("/shipments")
    public String shipments(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) String trackingActive,
            @RequestParam(required = false) Long deviceId,
            @RequestParam(required = false) String customerName,
            @RequestParam(required = false) String productSearch,
            Model model,
            RedirectAttributes redirectAttributes) {
        
        try {
            // Validazione intervallo date
            LocalDate start = null;
            LocalDate end = null;
            
            if (startDate != null && !startDate.trim().isEmpty()) {
                try {
                    start = LocalDate.parse(startDate);
                } catch (DateTimeParseException e) {
                    redirectAttributes.addFlashAttribute("error", "Formato data di inizio non valido. Utilizzare il formato YYYY-MM-DD (es: 2026-01-28)");
                    return "redirect:/web/shipments";
                }
            }
            
            if (endDate != null && !endDate.trim().isEmpty()) {
                try {
                    end = LocalDate.parse(endDate);
                } catch (DateTimeParseException e) {
                    redirectAttributes.addFlashAttribute("error", "Formato data di fine non valido. Utilizzare il formato YYYY-MM-DD (es: 2026-01-28)");
                    return "redirect:/web/shipments";
                }
            }
            
            if (start != null && end != null && start.isAfter(end)) {
                redirectAttributes.addFlashAttribute("error", "La data di inizio non può essere successiva alla data di fine");
                return "redirect:/web/shipments";
            }
            
            // Conversione trackingActive
            Boolean tracking = null;
            if (trackingActive != null && !trackingActive.trim().isEmpty()) {
                tracking = Boolean.parseBoolean(trackingActive);
            }
            
            // Normalizzazione stringhe di ricerca
            String customer = (customerName != null && !customerName.trim().isEmpty()) ? customerName.trim() : null;
            String product = (productSearch != null && !productSearch.trim().isEmpty()) ? productSearch.trim() : null;
            
            // Recupera le spedizioni filtrate
            List<Shipment> shipments;
            if (start == null && end == null && tracking == null && deviceId == null && customer == null && product == null) {
                shipments = shipmentService.getAllShipments();
            } else {
                shipments = shipmentService.getFilteredShipments(start, end, tracking, deviceId, customer, product);
            }
            
            // Aggiungi i dati al model
            model.addAttribute("shipments", shipments);
            model.addAttribute("customers", customerRepository.findAll());
            model.addAttribute("devices", deviceRepository.findAll());
            
            // Mantieni i valori dei filtri per la visualizzazione
            model.addAttribute("startDate", startDate);
            model.addAttribute("endDate", endDate);
            model.addAttribute("trackingActive", trackingActive);
            model.addAttribute("deviceId", deviceId);
            model.addAttribute("customerName", customerName);
            model.addAttribute("productSearch", productSearch);
            
            // Messaggio se non ci sono risultati
            if (shipments.isEmpty() && (start != null || end != null || tracking != null || deviceId != null || customer != null || product != null)) {
                model.addAttribute("info", "Nessuna spedizione trovata corrispondente ai criteri di ricerca");
            }
            
            return "shipments";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Errore durante il recupero delle spedizioni: " + e.getMessage());
            return "redirect:/web/shipments";
        }
    }

    // Visualizza singola spedizione
    @GetMapping("/shipment/{id}")
    public String viewShipment(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Shipment> shipment = shipmentService.getShipmentByIdWithProducts(id);
        if (shipment.isPresent()) {
            model.addAttribute("shipment", shipment.get());
            List<Device> availableDevices = deviceMockService.getAvailableDevices();
            model.addAttribute("availableDevices", availableDevices);
            return "shipment";
        }
        redirectAttributes.addFlashAttribute("error", "Spedizione non trovata");
        return "redirect:/web/shipments";
    }

    // Marca spedizione come consegnata
    @PostMapping("/shipment/{id}/markDelivered")
    public String markAsDelivered(@PathVariable Long id,
                                  RedirectAttributes redirectAttributes) {
        try {
            shipmentService.markAsDelivered(id);
            redirectAttributes.addFlashAttribute("success", 
                "Spedizione marcata come consegnata. Device decommissionato e tracking disattivato.");
            return "redirect:/web/shipment/" + id;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Errore: " + e.getMessage());
            return "redirect:/web/shipment/" + id;
        }
    }

    // Alloca device a spedizione - GET
    @GetMapping("/shipment/{id}/allocate")
    public String allocationForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Shipment> shipment = shipmentService.getShipmentById(id);
        if (shipment.isPresent()) {
            Shipment s = shipment.get();
            model.addAttribute("shipment", s);
            List<Device> availableDevices = deviceMockService.getAvailableDevices();
            // Se c'è già un device associato, aggiungilo alla lista dei device disponibili per la sostituzione
            if (s.getDevice() != null) {
                availableDevices.add(s.getDevice());
            }
            model.addAttribute("availableDevices", availableDevices);
            model.addAttribute("hasExistingDevice", s.getDevice() != null);
            return "shipmentAllocate";
        }
        redirectAttributes.addFlashAttribute("error", "Spedizione non trovata");
        return "redirect:/web/shipments";
    }

    // Alloca device a spedizione - POST
    @PostMapping("/shipment/{id}/allocate")
    public String allocateDevice(@PathVariable Long id,
                                 @RequestParam Long deviceId,
                                 RedirectAttributes redirectAttributes) {
        try {
            Shipment shipment = shipmentService.allocateDevice(id, deviceId);
            redirectAttributes.addFlashAttribute("success", "Device allocato con successo alla spedizione ID: " + shipment.getId());
            return "redirect:/web/shipment/" + id;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Errore nell'allocazione del device: " + e.getMessage());
            return "redirect:/web/shipment/" + id + "/allocate";
        }
    }

    // Dealloca device da spedizione
    @PostMapping("/shipment/{shipmentId}/deallocate/{deviceId}")
    public String deallocateDevice(@PathVariable Long shipmentId,
                                   @PathVariable Long deviceId,
                                   RedirectAttributes redirectAttributes) {
        try {
            shipmentService.deallocateDevice(shipmentId, deviceId);
            redirectAttributes.addFlashAttribute("success", "Device deallocato con successo");
            return "redirect:/web/shipment/" + shipmentId;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Errore nella deallocazione del device: " + e.getMessage());
            return "redirect:/web/shipment/" + shipmentId;
        }
    }

    // Elimina spedizione
    @PostMapping("/shipment/{id}/delete")
    public String deleteShipment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            shipmentService.deleteShipment(id);
            redirectAttributes.addFlashAttribute("success", "Spedizione eliminata con successo");
            return "redirect:/web/shipments";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Errore nell'eliminazione della spedizione: " + e.getMessage());
            return "redirect:/web/shipments";
        }
    }
}
