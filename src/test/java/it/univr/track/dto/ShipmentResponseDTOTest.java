package it.univr.track.dto;

import it.univr.track.entity.enumeration.DeviceStatus;
import it.univr.track.entity.enumeration.ShipmentStatus;
import org.junit.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Test unitari per ShipmentResponseDTO.
 * Verifica costruttori, getter, setter, equals, hashCode e toString.
 */
public class ShipmentResponseDTOTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyDTO() {
        ShipmentResponseDTO dto = new ShipmentResponseDTO();
        
        assertNotNull(dto);
        assertNull(dto.getId());
        assertNull(dto.getDestinationAddress());
        assertNull(dto.getCustomer());
    }

    @Test
    public void testAllArgsConstructor_SetsAllFields() {
        Long id = 1L;
        String destinationAddress = "Via Roma 1";
        Boolean trackingActive = true;
        CustomerDTO customer = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        List<ShipmentProductDTO> shipmentProducts = new ArrayList<>();
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        LocalDate deliveryDate = null;
        String notes = "Test notes";
        ShipmentStatus status = ShipmentStatus.TO_DELIVER;
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now();
        DeviceDTO device = new DeviceDTO(1L, DeviceStatus.IN_USE);
        
        ShipmentResponseDTO dto = new ShipmentResponseDTO(
            id, destinationAddress, trackingActive, customer, shipmentProducts,
            scheduledDate, deliveryDate, notes, status, createdAt, updatedAt, device
        );
        
        assertEquals(id, dto.getId());
        assertEquals(destinationAddress, dto.getDestinationAddress());
        assertEquals(trackingActive, dto.getTrackingActive());
        assertEquals(customer, dto.getCustomer());
        assertEquals(shipmentProducts, dto.getShipmentProducts());
        assertEquals(scheduledDate, dto.getScheduledDate());
        assertEquals(deliveryDate, dto.getDeliveryDate());
        assertEquals(notes, dto.getNotes());
        assertEquals(status, dto.getStatus());
        assertEquals(createdAt, dto.getCreatedAt());
        assertEquals(updatedAt, dto.getUpdatedAt());
        assertEquals(device, dto.getDevice());
    }

    @Test
    public void testSetters_UpdateFields() {
        ShipmentResponseDTO dto = new ShipmentResponseDTO();
        CustomerDTO customer = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        DeviceDTO device = new DeviceDTO(1L, DeviceStatus.IN_USE);
        
        dto.setId(1L);
        dto.setDestinationAddress("Via Roma 1");
        dto.setTrackingActive(true);
        dto.setCustomer(customer);
        dto.setScheduledDate(LocalDate.now().plusDays(1));
        dto.setStatus(ShipmentStatus.TO_DELIVER);
        dto.setDevice(device);
        
        assertEquals(1L, dto.getId().longValue());
        assertEquals("Via Roma 1", dto.getDestinationAddress());
        assertTrue(dto.getTrackingActive());
        assertEquals(customer, dto.getCustomer());
        assertNotNull(dto.getScheduledDate());
        assertEquals(ShipmentStatus.TO_DELIVER, dto.getStatus());
        assertEquals(device, dto.getDevice());
    }

    @Test
    public void testEquals_SameValues_ReturnsTrue() {
        CustomerDTO customer = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now();
        
        ShipmentResponseDTO dto1 = new ShipmentResponseDTO(
            1L, "Via Roma 1", true, customer, new ArrayList<>(),
            scheduledDate, null, "Test notes", ShipmentStatus.TO_DELIVER, createdAt, updatedAt, null
        );
        ShipmentResponseDTO dto2 = new ShipmentResponseDTO(
            1L, "Via Roma 1", true, customer, new ArrayList<>(),
            scheduledDate, null, "Test notes", ShipmentStatus.TO_DELIVER, createdAt, updatedAt, null
        );
        
        assertEquals(dto1, dto2);
    }

    @Test
    public void testHashCode_SameValues_ReturnsSameHashCode() {
        CustomerDTO customer = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now();
        
        ShipmentResponseDTO dto1 = new ShipmentResponseDTO(
            1L, "Via Roma 1", true, customer, new ArrayList<>(),
            scheduledDate, null, "Test notes", ShipmentStatus.TO_DELIVER, createdAt, updatedAt, null
        );
        ShipmentResponseDTO dto2 = new ShipmentResponseDTO(
            1L, "Via Roma 1", true, customer, new ArrayList<>(),
            scheduledDate, null, "Test notes", ShipmentStatus.TO_DELIVER, createdAt, updatedAt, null
        );
        
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    @Test
    public void testToString_ContainsFields() {
        ShipmentResponseDTO dto = new ShipmentResponseDTO(
            1L, "Via Roma 1", true, null, new ArrayList<>(),
            LocalDate.now().plusDays(1), null, "Test notes", ShipmentStatus.TO_DELIVER, 
            LocalDateTime.now(), LocalDateTime.now(), null
        );
        String toString = dto.toString();
        
        assertNotNull(toString);
        assertTrue(toString.contains("Via Roma 1"));
    }
}
