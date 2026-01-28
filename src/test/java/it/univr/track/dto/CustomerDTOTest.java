package it.univr.track.dto;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per CustomerDTO.
 * Verifica costruttori, getter, setter, equals, hashCode e toString.
 */
public class CustomerDTOTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyDTO() {
        CustomerDTO dto = new CustomerDTO();
        
        assertNotNull(dto);
        assertNull(dto.getId());
        assertNull(dto.getName());
    }

    @Test
    public void testAllArgsConstructor_SetsAllFields() {
        Long id = 1L;
        String name = "Mario Rossi";
        String address = "Via Roma 1";
        String city = "Milano";
        String telephoneNumber = "02-1234567";
        String email = "mario@email.com";
        
        CustomerDTO dto = new CustomerDTO(id, name, address, city, telephoneNumber, email);
        
        assertEquals(id, dto.getId());
        assertEquals(name, dto.getName());
        assertEquals(address, dto.getAddress());
        assertEquals(city, dto.getCity());
        assertEquals(telephoneNumber, dto.getTelephoneNumber());
        assertEquals(email, dto.getEmail());
    }

    @Test
    public void testSetters_UpdateFields() {
        CustomerDTO dto = new CustomerDTO();
        
        dto.setId(1L);
        dto.setName("Mario Rossi");
        dto.setAddress("Via Roma 1");
        dto.setCity("Milano");
        dto.setTelephoneNumber("02-1234567");
        dto.setEmail("mario@email.com");
        
        assertEquals(1L, dto.getId().longValue());
        assertEquals("Mario Rossi", dto.getName());
        assertEquals("Via Roma 1", dto.getAddress());
        assertEquals("Milano", dto.getCity());
        assertEquals("02-1234567", dto.getTelephoneNumber());
        assertEquals("mario@email.com", dto.getEmail());
    }

    @Test
    public void testEquals_SameValues_ReturnsTrue() {
        CustomerDTO dto1 = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        CustomerDTO dto2 = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        
        assertEquals(dto1, dto2);
    }

    @Test
    public void testEquals_DifferentValues_ReturnsFalse() {
        CustomerDTO dto1 = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        CustomerDTO dto2 = new CustomerDTO(2L, "Luigi Verdi", "Via Garibaldi 2", "Roma", "06-7654321", "luigi@email.com");
        
        assertNotEquals(dto1, dto2);
    }

    @Test
    public void testHashCode_SameValues_ReturnsSameHashCode() {
        CustomerDTO dto1 = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        CustomerDTO dto2 = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    @Test
    public void testToString_ContainsFields() {
        CustomerDTO dto = new CustomerDTO(1L, "Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        String toString = dto.toString();
        
        assertNotNull(toString);
        assertTrue(toString.contains("Mario Rossi"));
        assertTrue(toString.contains("1"));
    }
}
