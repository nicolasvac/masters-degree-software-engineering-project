package it.univr.track.entity.enumeration;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per tutte le enumerazioni.
 * Verifica che i valori delle enum siano corretti.
 */
public class EnumerationTest {

    @Test
    public void testDeviceStatus_Values() {
        DeviceStatus[] values = DeviceStatus.values();
        
        assertEquals(2, values.length);
        assertEquals(DeviceStatus.READY, values[0]);
        assertEquals(DeviceStatus.IN_USE, values[1]);
    }

    @Test
    public void testDeviceStatus_ValueOf() {
        assertEquals(DeviceStatus.READY, DeviceStatus.valueOf("READY"));
        assertEquals(DeviceStatus.IN_USE, DeviceStatus.valueOf("IN_USE"));
    }

    @Test
    public void testGender_Values() {
        Gender[] values = Gender.values();
        
        assertEquals(2, values.length);
        assertEquals(Gender.MALE, values[0]);
        assertEquals(Gender.FEMALE, values[1]);
    }

    @Test
    public void testGender_ValueOf() {
        assertEquals(Gender.MALE, Gender.valueOf("MALE"));
        assertEquals(Gender.FEMALE, Gender.valueOf("FEMALE"));
    }

    @Test
    public void testRole_Values() {
        Role[] values = Role.values();
        
        assertEquals(2, values.length);
        assertEquals(Role.ADMIN, values[0]);
        assertEquals(Role.USER, values[1]);
    }

    @Test
    public void testRole_ValueOf() {
        assertEquals(Role.ADMIN, Role.valueOf("ADMIN"));
        assertEquals(Role.USER, Role.valueOf("USER"));
    }

    @Test
    public void testShipmentStatus_Values() {
        ShipmentStatus[] values = ShipmentStatus.values();
        
        assertEquals(2, values.length);
        assertEquals(ShipmentStatus.TO_DELIVER, values[0]);
        assertEquals(ShipmentStatus.DELIVERED, values[1]);
    }

    @Test
    public void testShipmentStatus_ValueOf() {
        assertEquals(ShipmentStatus.TO_DELIVER, ShipmentStatus.valueOf("TO_DELIVER"));
        assertEquals(ShipmentStatus.DELIVERED, ShipmentStatus.valueOf("DELIVERED"));
    }

    @Test
    public void testEnum_Ordinal() {
        assertEquals(0, DeviceStatus.READY.ordinal());
        assertEquals(1, DeviceStatus.IN_USE.ordinal());
        
        assertEquals(0, Gender.MALE.ordinal());
        assertEquals(1, Gender.FEMALE.ordinal());
        
        assertEquals(0, Role.ADMIN.ordinal());
        assertEquals(1, Role.USER.ordinal());
        
        assertEquals(0, ShipmentStatus.TO_DELIVER.ordinal());
        assertEquals(1, ShipmentStatus.DELIVERED.ordinal());
    }

    @Test
    public void testEnum_Name() {
        assertEquals("READY", DeviceStatus.READY.name());
        assertEquals("IN_USE", DeviceStatus.IN_USE.name());
        
        assertEquals("MALE", Gender.MALE.name());
        assertEquals("FEMALE", Gender.FEMALE.name());
        
        assertEquals("ADMIN", Role.ADMIN.name());
        assertEquals("USER", Role.USER.name());
        
        assertEquals("TO_DELIVER", ShipmentStatus.TO_DELIVER.name());
        assertEquals("DELIVERED", ShipmentStatus.DELIVERED.name());
    }
}
