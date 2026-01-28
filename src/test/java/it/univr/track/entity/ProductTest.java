package it.univr.track.entity;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per Product entity.
 * Verifica costruttori, getter, setter e ereditarietà da AbstractEntity.
 */
public class ProductTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyProduct() {
        Product product = new Product();
        
        assertNotNull(product);
        assertNull(product.getId());
        assertNull(product.getCode());
    }

    @Test
    public void testConstructor_SetsAllFields() {
        String code = "PROD001";
        String name = "Laptop";
        String description = "Computer portatile";
        
        Product product = new Product(code, name, description);
        
        assertEquals(code, product.getCode());
        assertEquals(name, product.getName());
        assertEquals(description, product.getDescription());
    }

    @Test
    public void testSetters_UpdateFields() {
        Product product = new Product();
        
        product.setCode("PROD001");
        product.setName("Laptop");
        product.setDescription("Computer portatile");
        
        assertEquals("PROD001", product.getCode());
        assertEquals("Laptop", product.getName());
        assertEquals("Computer portatile", product.getDescription());
    }

    @Test
    public void testExtendsAbstractEntity() {
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        
        assertTrue(product instanceof AbstractEntity);
    }
}
