package it.univr.track.repository;

import it.univr.track.entity.Product;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

import static org.junit.Assert.*;

/**
 * Test unitari per ProductRepository.
 * Verifica le operazioni CRUD e le query custom.
 */
@RunWith(SpringRunner.class)
@DataJpaTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    public void testSave_WithValidProduct_SavesSuccessfully() {
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        
        Product saved = productRepository.save(product);
        
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("PROD001", saved.getCode());
        assertEquals("Laptop", saved.getName());
    }

    @Test
    public void testFindById_WhenExists_ReturnsProduct() {
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        Product saved = productRepository.save(product);
        
        Optional<Product> found = productRepository.findById(saved.getId());
        
        assertTrue(found.isPresent());
        assertEquals("PROD001", found.get().getCode());
    }

    @Test
    public void testFindById_WhenNotExists_ReturnsEmpty() {
        Optional<Product> found = productRepository.findById(999L);
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindByCode_WhenExists_ReturnsProduct() {
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        productRepository.save(product);
        
        Optional<Product> found = productRepository.findByCode("PROD001");
        
        assertTrue(found.isPresent());
        assertEquals("PROD001", found.get().getCode());
        assertEquals("Laptop", found.get().getName());
    }

    @Test
    public void testFindByCode_WhenNotExists_ReturnsEmpty() {
        Optional<Product> found = productRepository.findByCode("NONEXISTENT");
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindByName_WhenExists_ReturnsProduct() {
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        productRepository.save(product);
        
        Optional<Product> found = productRepository.findByName("Laptop");
        
        assertTrue(found.isPresent());
        assertEquals("Laptop", found.get().getName());
    }

    @Test
    public void testFindByName_WhenNotExists_ReturnsEmpty() {
        Optional<Product> found = productRepository.findByName("Non Esistente");
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindByName_IsCaseSensitive() {
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        productRepository.save(product);
        
        Optional<Product> found = productRepository.findByName("laptop");
        
        // La ricerca è case-sensitive, quindi non dovrebbe trovare nulla
        assertFalse(found.isPresent());
    }

    @Test
    public void testDelete_RemovesProduct() {
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        Product saved = productRepository.save(product);
        Long id = saved.getId();
        
        productRepository.delete(saved);
        
        Optional<Product> found = productRepository.findById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindAll_ReturnsAllProducts() {
        Product product1 = new Product("PROD001", "Laptop", "Computer portatile");
        Product product2 = new Product("PROD002", "Mouse", "Mouse ottico");
        
        productRepository.save(product1);
        productRepository.save(product2);
        
        assertEquals(2, productRepository.findAll().size());
    }
}
