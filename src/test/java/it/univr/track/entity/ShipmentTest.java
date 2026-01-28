package it.univr.track.entity;

import it.univr.track.entity.enumeration.DeviceStatus;
import it.univr.track.entity.enumeration.ShipmentStatus;
import org.junit.Test;

import java.lang.reflect.Method;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.Assert.*;

/**
 * Test unitari per Shipment entity.
 * Verifica costruttori, getter, setter, metodi business e lifecycle callbacks.
 */
public class ShipmentTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyShipment() {
        Shipment shipment = new Shipment();
        
        assertNotNull(shipment);
        assertNull(shipment.getId());
        assertNull(shipment.getDestinationAddress());
        assertFalse(shipment.getTrackingActive());
        assertEquals(ShipmentStatus.TO_DELIVER, shipment.getStatus());
        assertNotNull(shipment.getDevices());
        assertNotNull(shipment.getShipmentProducts());
    }

    @Test
    public void testConstructor_WithDestinationAddress_CreatesShipment() {
        String destinationAddress = "Via Roma 1";
        
        Shipment shipment = new Shipment(destinationAddress);
        
        assertEquals(destinationAddress, shipment.getDestinationAddress());
        assertFalse(shipment.getTrackingActive());
        assertEquals(ShipmentStatus.TO_DELIVER, shipment.getStatus());
        assertNotNull(shipment.getDevices());
        assertTrue(shipment.getDevices().isEmpty());
        assertNotNull(shipment.getShipmentProducts());
        assertTrue(shipment.getShipmentProducts().isEmpty());
    }

    @Test
    public void testConstructor_WithAllFields_CreatesShipment() {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        String destinationAddress = "Via Garibaldi 25";
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        String notes = "Test notes";
        
        Shipment shipment = new Shipment(customer, destinationAddress, scheduledDate, notes);
        
        assertEquals(customer, shipment.getCustomer());
        assertEquals(destinationAddress, shipment.getDestinationAddress());
        assertEquals(scheduledDate, shipment.getScheduledDate());
        assertEquals(notes, shipment.getNotes());
        assertFalse(shipment.getTrackingActive());
        assertEquals(ShipmentStatus.TO_DELIVER, shipment.getStatus());
    }

    @Test
    public void testGetDevice_WhenNoDevices_ReturnsNull() {
        Shipment shipment = new Shipment("Via Roma 1");
        
        assertNull(shipment.getDevice());
    }

    @Test
    public void testGetDevice_WhenHasDevice_ReturnsFirstDevice() {
        Shipment shipment = new Shipment("Via Roma 1");
        Device device1 = new Device(DeviceStatus.IN_USE);
        Device device2 = new Device(DeviceStatus.READY);
        
        shipment.getDevices().add(device1);
        shipment.getDevices().add(device2);
        
        assertEquals(device1, shipment.getDevice());
    }

    @Test
    public void testGetDevice_WhenHasMultipleDevices_ReturnsFirst() {
        Shipment shipment = new Shipment("Via Roma 1");
        Device device1 = new Device(DeviceStatus.IN_USE);
        Device device2 = new Device(DeviceStatus.READY);
        
        shipment.getDevices().add(device1);
        shipment.getDevices().add(device2);
        
        Device result = shipment.getDevice();
        assertNotNull(result);
        assertEquals(device1, result);
    }

    @Test
    public void testSetters_UpdateFields() {
        Shipment shipment = new Shipment("Via Roma 1");
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        LocalDate deliveryDate = LocalDate.now();
        
        shipment.setCustomer(customer);
        shipment.setScheduledDate(scheduledDate);
        shipment.setDeliveryDate(deliveryDate);
        shipment.setNotes("Updated notes");
        shipment.setTrackingActive(true);
        shipment.setStatus(ShipmentStatus.DELIVERED);
        
        assertEquals(customer, shipment.getCustomer());
        assertEquals(scheduledDate, shipment.getScheduledDate());
        assertEquals(deliveryDate, shipment.getDeliveryDate());
        assertEquals("Updated notes", shipment.getNotes());
        assertTrue(shipment.getTrackingActive());
        assertEquals(ShipmentStatus.DELIVERED, shipment.getStatus());
    }

    @Test
    public void testOnCreate_LifecycleCallback_SetsTimestamps() throws Exception {
        Shipment shipment = new Shipment("Via Roma 1");
        
        // Invoca il metodo @PrePersist usando reflection
        Method onCreate = Shipment.class.getDeclaredMethod("onCreate");
        onCreate.setAccessible(true);
        onCreate.invoke(shipment);
        
        assertNotNull(shipment.getCreatedAt());
        assertNotNull(shipment.getUpdatedAt());
        assertTrue(shipment.getCreatedAt().isBefore(LocalDateTime.now().plusSeconds(1)));
        assertTrue(shipment.getUpdatedAt().isBefore(LocalDateTime.now().plusSeconds(1)));
    }

    @Test
    public void testOnUpdate_LifecycleCallback_UpdatesTimestamp() throws Exception {
        Shipment shipment = new Shipment("Via Roma 1");
        
        // Imposta createdAt iniziale
        LocalDateTime initialCreatedAt = LocalDateTime.now().minusHours(1);
        shipment.setCreatedAt(initialCreatedAt);
        shipment.setUpdatedAt(initialCreatedAt);
        
        // Attendi un momento per assicurarsi che il timestamp sia diverso
        Thread.sleep(100);
        
        // Invoca il metodo @PreUpdate usando reflection
        Method onUpdate = Shipment.class.getDeclaredMethod("onUpdate");
        onUpdate.setAccessible(true);
        onUpdate.invoke(shipment);
        
        assertEquals(initialCreatedAt, shipment.getCreatedAt());
        assertTrue(shipment.getUpdatedAt().isAfter(initialCreatedAt));
    }

    @Test
    public void testExtendsAbstractEntity() {
        Shipment shipment = new Shipment("Via Roma 1");
        
        assertTrue(shipment instanceof AbstractEntity);
    }
}
