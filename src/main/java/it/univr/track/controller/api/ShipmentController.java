package it.univr.track.controller.api;

import it.univr.track.dto.ShipmentDTO;
import it.univr.track.dto.ShipmentResponseDTO;
import it.univr.track.entity.Shipment;
import it.univr.track.exception.*;
import it.univr.track.mapper.ShipmentMapper;
import it.univr.track.service.ShipmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;
    
    @Autowired
    private ShipmentMapper shipmentMapper;

    // Crea una spedizione
    @PostMapping("/shipment")
    public ResponseEntity<?> createShipment(@Valid @RequestBody ShipmentDTO shipmentDTO) {
        try {
            Shipment shipment = shipmentService.createShipment(
                shipmentDTO.getCustomerId(),
                shipmentDTO.getDestinationAddress(),
                shipmentDTO.getScheduledDate(),
                shipmentDTO.getNotes(),
                shipmentDTO.getProducts()
            );
            // Carica la spedizione con i prodotti per il mapping completo
            Optional<Shipment> shipmentWithProducts = shipmentService.getShipmentByIdWithProducts(shipment.getId());
            ShipmentResponseDTO responseDTO = shipmentMapper.toDTO(shipmentWithProducts.orElse(shipment));
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
        } catch (InvalidDataException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (CustomerNotFoundException | ProductNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore nella creazione della spedizione: " + e.getMessage());
        }
    }

    // Leggi una spedizione
    @GetMapping("/shipment/{shipmentId}")
    public ResponseEntity<?> readShipment(@PathVariable("shipmentId") Long id) {
        Optional<Shipment> shipment = shipmentService.getShipmentByIdWithProducts(id);
        if (shipment.isPresent()) {
            ShipmentResponseDTO responseDTO = shipmentMapper.toDTO(shipment.get());
            return ResponseEntity.ok(responseDTO);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Spedizione non trovata con id: " + id);
    }

    // Elimina una spedizione
    @DeleteMapping("/shipment/{shipmentId}")
    public ResponseEntity<?> deleteShipment(@PathVariable("shipmentId") Long id) {
        try {
            shipmentService.deleteShipment(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Spedizione eliminata con successo");
            return ResponseEntity.ok(response);
        } catch (ShipmentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore nell'eliminazione della spedizione: " + e.getMessage());
        }
    }

    // Lista tutte le spedizioni
    @GetMapping("/shipments")
    public ResponseEntity<List<ShipmentResponseDTO>> readShipments() {
        List<Shipment> shipments = shipmentService.getAllShipments();
        List<ShipmentResponseDTO> responseDTOs = shipmentMapper.toDTOList(shipments);
        return ResponseEntity.ok(responseDTOs);
    }


    // Alloca un device a una spedizione
    @PostMapping("/shipment/{shipmentId}/allocate")
    public ResponseEntity<?> allocateDevice(@PathVariable("shipmentId") Long shipmentId, @RequestBody Map<String, Long> request) {
        try {
            Long deviceId = request.get("deviceId");
            if (deviceId == null) {
                return ResponseEntity.badRequest().body("Campo obbligatorio mancante: deviceId");
            }
            
            Shipment shipment = shipmentService.allocateDevice(shipmentId, deviceId);
            // Carica la spedizione con i prodotti per il mapping completo
            Optional<Shipment> shipmentWithProducts = shipmentService.getShipmentByIdWithProducts(shipment.getId());
            ShipmentResponseDTO responseDTO = shipmentMapper.toDTO(shipmentWithProducts.orElse(shipment));
            return ResponseEntity.ok(responseDTO);
        } catch (ShipmentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (DeviceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (DeviceAlreadyAllocatedException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (DeviceNotAvailableException | InvalidDataException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore nell'allocazione del device: " + e.getMessage());
        }
    }

    // Dealloca un device da una spedizione
    @PostMapping("/shipment/{shipmentId}/deallocate")
    public ResponseEntity<?> deallocateDevice(@PathVariable("shipmentId") Long shipmentId, @RequestBody Map<String, Long> request) {
        try {
            Long deviceId = request.get("deviceId");
            if (deviceId == null) {
                return ResponseEntity.badRequest().body("Campo obbligatorio mancante: deviceId");
            }
            
            Shipment shipment = shipmentService.deallocateDevice(shipmentId, deviceId);
            // Carica la spedizione con i prodotti per il mapping completo
            Optional<Shipment> shipmentWithProducts = shipmentService.getShipmentByIdWithProducts(shipment.getId());
            ShipmentResponseDTO responseDTO = shipmentMapper.toDTO(shipmentWithProducts.orElse(shipment));
            return ResponseEntity.ok(responseDTO);
        } catch (ShipmentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (DeviceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (DeviceNotAllocatedToShipmentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Errore nella deallocazione del device: " + e.getMessage());
        }
    }
}
