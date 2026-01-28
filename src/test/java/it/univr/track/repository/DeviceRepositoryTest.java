package it.univr.track.repository;

import it.univr.track.entity.Device;
import it.univr.track.entity.enumeration.DeviceStatus;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

import static org.junit.Assert.*;

/**
 * Test unitari per DeviceRepository.
 * Verifica le operazioni CRUD base.
 */
@RunWith(SpringRunner.class)
@DataJpaTest
public class DeviceRepositoryTest {

    @Autowired
    private DeviceRepository deviceRepository;

    @Test
    public void testSave_WithValidDevice_SavesSuccessfully() {
        Device device = new Device(DeviceStatus.READY);
        
        Device saved = deviceRepository.save(device);
        
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals(DeviceStatus.READY, saved.getStatus());
    }

    @Test
    public void testSave_WithInUseStatus_SavesSuccessfully() {
        Device device = new Device(DeviceStatus.IN_USE);
        
        Device saved = deviceRepository.save(device);
        
        assertNotNull(saved);
        assertEquals(DeviceStatus.IN_USE, saved.getStatus());
    }

    @Test
    public void testFindById_WhenExists_ReturnsDevice() {
        Device device = new Device(DeviceStatus.READY);
        Device saved = deviceRepository.save(device);
        
        Optional<Device> found = deviceRepository.findById(saved.getId());
        
        assertTrue(found.isPresent());
        assertEquals(DeviceStatus.READY, found.get().getStatus());
    }

    @Test
    public void testFindById_WhenNotExists_ReturnsEmpty() {
        Optional<Device> found = deviceRepository.findById(999L);
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testDelete_RemovesDevice() {
        Device device = new Device(DeviceStatus.READY);
        Device saved = deviceRepository.save(device);
        Long id = saved.getId();
        
        deviceRepository.delete(saved);
        
        Optional<Device> found = deviceRepository.findById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindAll_ReturnsAllDevices() {
        Device device1 = new Device(DeviceStatus.READY);
        Device device2 = new Device(DeviceStatus.IN_USE);
        
        deviceRepository.save(device1);
        deviceRepository.save(device2);
        
        assertEquals(2, deviceRepository.findAll().size());
    }

    @Test
    public void testUpdate_ChangesStatus() {
        Device device = new Device(DeviceStatus.READY);
        Device saved = deviceRepository.save(device);
        
        saved.setStatus(DeviceStatus.IN_USE);
        Device updated = deviceRepository.save(saved);
        
        assertEquals(DeviceStatus.IN_USE, updated.getStatus());
    }
}
