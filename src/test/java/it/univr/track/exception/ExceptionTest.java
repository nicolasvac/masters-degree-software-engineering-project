package it.univr.track.exception;

import it.univr.track.entity.enumeration.DeviceStatus;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per tutte le eccezioni custom del sistema.
 * Verifica che i costruttori funzionino correttamente e che i messaggi siano appropriati.
 */
public class ExceptionTest {

    @Test
    public void testCustomerNotFoundException_WithMessage() {
        String message = "Cliente non trovato";
        CustomerNotFoundException exception = new CustomerNotFoundException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testCustomerNotFoundException_WithId() {
        Long id = 123L;
        CustomerNotFoundException exception = new CustomerNotFoundException(id);
        
        assertNotNull(exception);
        assertEquals("Cliente non trovato con id: " + id, exception.getMessage());
    }

    @Test
    public void testDeviceNotFoundException_WithMessage() {
        String message = "Device non trovato";
        DeviceNotFoundException exception = new DeviceNotFoundException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testDeviceNotFoundException_WithId() {
        Long id = 456L;
        DeviceNotFoundException exception = new DeviceNotFoundException(id);
        
        assertNotNull(exception);
        assertEquals("Device non trovato con id: " + id, exception.getMessage());
    }

    @Test
    public void testProductNotFoundException_WithMessage() {
        String message = "Prodotto non trovato";
        ProductNotFoundException exception = new ProductNotFoundException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testProductNotFoundException_WithId() {
        Long id = 789L;
        ProductNotFoundException exception = new ProductNotFoundException(id);
        
        assertNotNull(exception);
        assertEquals("Prodotto non trovato con id: " + id, exception.getMessage());
    }

    @Test
    public void testShipmentNotFoundException_WithMessage() {
        String message = "Spedizione non trovata";
        ShipmentNotFoundException exception = new ShipmentNotFoundException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testShipmentNotFoundException_WithId() {
        Long id = 321L;
        ShipmentNotFoundException exception = new ShipmentNotFoundException(id);
        
        assertNotNull(exception);
        assertEquals("Spedizione non trovata con id: " + id, exception.getMessage());
    }

    @Test
    public void testInvalidDataException_WithMessage() {
        String message = "Dati non validi";
        InvalidDataException exception = new InvalidDataException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testDeviceAlreadyAllocatedException_WithMessage() {
        String message = "Device già allocato";
        DeviceAlreadyAllocatedException exception = new DeviceAlreadyAllocatedException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testDeviceAlreadyAllocatedException_WithIds() {
        Long deviceId = 1L;
        Long shipmentId = 2L;
        DeviceAlreadyAllocatedException exception = new DeviceAlreadyAllocatedException(deviceId, shipmentId);
        
        assertNotNull(exception);
        assertEquals("Il device con id " + deviceId + " è già allocato alla spedizione con id: " + shipmentId, 
                     exception.getMessage());
    }

    @Test
    public void testDeviceNotAvailableException_WithMessage() {
        String message = "Device non disponibile";
        DeviceNotAvailableException exception = new DeviceNotAvailableException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testDeviceNotAvailableException_WithIdAndStatus() {
        Long deviceId = 1L;
        DeviceStatus status = DeviceStatus.IN_USE;
        DeviceNotAvailableException exception = new DeviceNotAvailableException(deviceId, status);
        
        assertNotNull(exception);
        assertEquals("Il device con id " + deviceId + " non è disponibile (stato: " + status + ")", 
                     exception.getMessage());
    }

    @Test
    public void testDeviceNotAllocatedToShipmentException_WithMessage() {
        String message = "Device non allocato";
        DeviceNotAllocatedToShipmentException exception = new DeviceNotAllocatedToShipmentException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testDeviceNotAllocatedToShipmentException_WithIds() {
        Long deviceId = 1L;
        Long shipmentId = 2L;
        DeviceNotAllocatedToShipmentException exception = new DeviceNotAllocatedToShipmentException(deviceId, shipmentId);
        
        assertNotNull(exception);
        assertEquals("Il device con id " + deviceId + " non è allocato alla spedizione con id: " + shipmentId, 
                     exception.getMessage());
    }

    @Test
    public void testShipmentAlreadyDeliveredException_WithMessage() {
        String message = "Spedizione già consegnata";
        ShipmentAlreadyDeliveredException exception = new ShipmentAlreadyDeliveredException(message);
        
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    public void testShipmentAlreadyDeliveredException_WithId() {
        Long shipmentId = 123L;
        ShipmentAlreadyDeliveredException exception = new ShipmentAlreadyDeliveredException(shipmentId);
        
        assertNotNull(exception);
        assertEquals("La spedizione con id " + shipmentId + " è già stata consegnata", exception.getMessage());
    }
}
