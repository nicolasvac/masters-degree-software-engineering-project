package it.univr.track.entity;

import it.univr.track.entity.enumeration.DeviceStatus;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per Device entity.
 * Verifica costruttori, getter, setter, relazione con Shipment e ereditarietà da AbstractEntity.
 */
public class DeviceTest {

    @Test
    public void testNoArgsConstructor_CreatesDeviceWithDefaultStatus() {
        Device device = new Device();
        
        assertNotNull(device);
        assertNull(device.getId());
        assertEquals(DeviceStatus.READY, device.getStatus());
        assertNull(device.getShipment());
    }

    @Test
    public void testConstructor_WithStatus_SetsStatus() {
        Device device = new Device(DeviceStatus.IN_USE);
        
        assertEquals(DeviceStatus.IN_USE, device.getStatus());
    }

    @Test
    public void testSetters_UpdateFields() {
        Device device = new Device(DeviceStatus.READY);
        Shipment shipment = new Shipment("Via Roma 1");
        
        device.setStatus(DeviceStatus.IN_USE);
        device.setShipment(shipment);
        
        assertEquals(DeviceStatus.IN_USE, device.getStatus());
        assertEquals(shipment, device.getShipment());
    }

    @Test
    public void testSetShipment_AssociatesDeviceToShipment() {
        Device device = new Device(DeviceStatus.READY);
        Shipment shipment = new Shipment("Via Roma 1");
        
        device.setShipment(shipment);
        
        assertEquals(shipment, device.getShipment());
    }

    @Test
    public void testSetShipmentToNull_RemovesAssociation() {
        Device device = new Device(DeviceStatus.IN_USE);
        Shipment shipment = new Shipment("Via Roma 1");
        device.setShipment(shipment);
        
        device.setShipment(null);
        
        assertNull(device.getShipment());
    }

    @Test
    public void testExtendsAbstractEntity() {
        Device device = new Device(DeviceStatus.READY);
        
        assertTrue(device instanceof AbstractEntity);
    }
}
