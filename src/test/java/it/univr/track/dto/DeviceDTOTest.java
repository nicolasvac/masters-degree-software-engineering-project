package it.univr.track.dto;

import it.univr.track.entity.enumeration.DeviceStatus;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per DeviceDTO.
 * Verifica costruttori, getter, setter, equals, hashCode e toString.
 */
public class DeviceDTOTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyDTO() {
        DeviceDTO dto = new DeviceDTO();
        
        assertNotNull(dto);
        assertNull(dto.getId());
        assertNull(dto.getStatus());
    }

    @Test
    public void testAllArgsConstructor_SetsAllFields() {
        Long id = 1L;
        DeviceStatus status = DeviceStatus.READY;
        
        DeviceDTO dto = new DeviceDTO(id, status);
        
        assertEquals(id, dto.getId());
        assertEquals(status, dto.getStatus());
    }

    @Test
    public void testSetters_UpdateFields() {
        DeviceDTO dto = new DeviceDTO();
        
        dto.setId(1L);
        dto.setStatus(DeviceStatus.IN_USE);
        
        assertEquals(1L, dto.getId().longValue());
        assertEquals(DeviceStatus.IN_USE, dto.getStatus());
    }

    @Test
    public void testEquals_SameValues_ReturnsTrue() {
        DeviceDTO dto1 = new DeviceDTO(1L, DeviceStatus.READY);
        DeviceDTO dto2 = new DeviceDTO(1L, DeviceStatus.READY);
        
        assertEquals(dto1, dto2);
    }

    @Test
    public void testEquals_DifferentValues_ReturnsFalse() {
        DeviceDTO dto1 = new DeviceDTO(1L, DeviceStatus.READY);
        DeviceDTO dto2 = new DeviceDTO(2L, DeviceStatus.IN_USE);
        
        assertNotEquals(dto1, dto2);
    }

    @Test
    public void testHashCode_SameValues_ReturnsSameHashCode() {
        DeviceDTO dto1 = new DeviceDTO(1L, DeviceStatus.READY);
        DeviceDTO dto2 = new DeviceDTO(1L, DeviceStatus.READY);
        
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    @Test
    public void testToString_ContainsFields() {
        DeviceDTO dto = new DeviceDTO(1L, DeviceStatus.READY);
        String toString = dto.toString();
        
        assertNotNull(toString);
        assertTrue(toString.contains("1"));
        assertTrue(toString.contains("READY"));
    }
}
