package it.univr.track.dto;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per ShipmentProductDTO.
 * Verifica costruttori, getter, setter, equals, hashCode e toString.
 */
public class ShipmentProductDTOTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyDTO() {
        ShipmentProductDTO dto = new ShipmentProductDTO();
        
        assertNotNull(dto);
        assertNull(dto.getProduct());
        assertNull(dto.getQuantity());
    }

    @Test
    public void testAllArgsConstructor_SetsAllFields() {
        ProductDTO product = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        Integer quantity = 2;
        
        ShipmentProductDTO dto = new ShipmentProductDTO(product, quantity);
        
        assertEquals(product, dto.getProduct());
        assertEquals(quantity, dto.getQuantity());
    }

    @Test
    public void testSetters_UpdateFields() {
        ShipmentProductDTO dto = new ShipmentProductDTO();
        ProductDTO product = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        
        dto.setProduct(product);
        dto.setQuantity(2);
        
        assertEquals(product, dto.getProduct());
        assertEquals(2, dto.getQuantity().intValue());
    }

    @Test
    public void testEquals_SameValues_ReturnsTrue() {
        ProductDTO product = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        ShipmentProductDTO dto1 = new ShipmentProductDTO(product, 2);
        ShipmentProductDTO dto2 = new ShipmentProductDTO(product, 2);
        
        assertEquals(dto1, dto2);
    }

    @Test
    public void testEquals_DifferentValues_ReturnsFalse() {
        ProductDTO product1 = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        ProductDTO product2 = new ProductDTO(2L, "PROD002", "Mouse", "Mouse ottico");
        ShipmentProductDTO dto1 = new ShipmentProductDTO(product1, 2);
        ShipmentProductDTO dto2 = new ShipmentProductDTO(product2, 1);
        
        assertNotEquals(dto1, dto2);
    }

    @Test
    public void testHashCode_SameValues_ReturnsSameHashCode() {
        ProductDTO product = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        ShipmentProductDTO dto1 = new ShipmentProductDTO(product, 2);
        ShipmentProductDTO dto2 = new ShipmentProductDTO(product, 2);
        
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    @Test
    public void testToString_ContainsFields() {
        ProductDTO product = new ProductDTO(1L, "PROD001", "Laptop", "Computer portatile");
        ShipmentProductDTO dto = new ShipmentProductDTO(product, 2);
        String toString = dto.toString();
        
        assertNotNull(toString);
        assertTrue(toString.contains("2"));
    }
}
