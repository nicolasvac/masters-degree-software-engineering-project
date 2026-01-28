package it.univr.track.dto;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per ProductDTO.
 * Verifica costruttori, getter, setter, equals, hashCode e toString.
 */
public class ProductDTOTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyDTO() {
        ProductDTO dto = new ProductDTO();
        
        assertNotNull(dto);
        assertNull(dto.getId());
        assertNull(dto.getCode());
        assertNull(dto.getName());
    }

    @Test
    public void testAllArgsConstructor_SetsAllFields() {
        Long id = 1L;
        String code = "PROD001";
        String name = "Laptop";
        String description = "Computer portatile";
        
        ProductDTO dto = new ProductDTO(id, code, name, description);
        
        assertEquals(id, dto.getId());
        assertEquals(code, dto.getCode());
        assertEquals(name, dto.getName());
        assertEquals(description, dto.getDescription());
    }

    @Test
    public void testSetters_UpdateFields() {
        ProductDTO dto = new ProductDTO();
        
        dto.setId(1L);
        dto.setCode("PROD001");
        dto.setName("Laptop");
        dto.setDescription("Computer portatile");
        
        assertEquals(1L, dto.getId().longValue());
        assertEquals("PROD001", dto.getCode());
        assertEquals("Laptop", dto.getName());
        assertEquals("Computer portatile", dto.getDescription());
    }

    @Test
    public void testEquals_SameValues_ReturnsTrue() {
        ProductDTO dto1 = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        ProductDTO dto2 = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        
        assertEquals(dto1, dto2);
    }

    @Test
    public void testEquals_DifferentValues_ReturnsFalse() {
        ProductDTO dto1 = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        ProductDTO dto2 = new ProductDTO(2L, "PROD002", "Mouse", "Mouse ottico");
        
        assertNotEquals(dto1, dto2);
    }

    @Test
    public void testHashCode_SameValues_ReturnsSameHashCode() {
        ProductDTO dto1 = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        ProductDTO dto2 = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    @Test
    public void testToString_ContainsFields() {
        ProductDTO dto = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        String toString = dto.toString();
        
        assertNotNull(toString);
        assertTrue(toString.contains("PROD001"));
        assertTrue(toString.contains("Laptop"));
    }
}
