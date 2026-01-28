package it.univr.track.repository;

import it.univr.track.entity.Customer;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

import static org.junit.Assert.*;

/**
 * Test unitari per CustomerRepository.
 * Verifica le operazioni CRUD e le query custom.
 */
@RunWith(SpringRunner.class)
@DataJpaTest
public class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    public void testSave_WithValidCustomer_SavesSuccessfully() {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        
        Customer saved = customerRepository.save(customer);
        
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("Mario Rossi", saved.getName());
        assertEquals("Via Roma 1", saved.getAddress());
    }

    @Test
    public void testFindById_WhenExists_ReturnsCustomer() {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        Customer saved = customerRepository.save(customer);
        
        Optional<Customer> found = customerRepository.findById(saved.getId());
        
        assertTrue(found.isPresent());
        assertEquals("Mario Rossi", found.get().getName());
    }

    @Test
    public void testFindById_WhenNotExists_ReturnsEmpty() {
        Optional<Customer> found = customerRepository.findById(999L);
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindByName_WhenExists_ReturnsCustomer() {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        customerRepository.save(customer);
        
        Optional<Customer> found = customerRepository.findByName("Mario Rossi");
        
        assertTrue(found.isPresent());
        assertEquals("Mario Rossi", found.get().getName());
    }

    @Test
    public void testFindByName_WhenNotExists_ReturnsEmpty() {
        Optional<Customer> found = customerRepository.findByName("Non Esistente");
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindByName_IsCaseSensitive() {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        customerRepository.save(customer);
        
        Optional<Customer> found = customerRepository.findByName("mario rossi");
        
        // La ricerca è case-sensitive, quindi non dovrebbe trovare nulla
        assertFalse(found.isPresent());
    }

    @Test
    public void testDelete_RemovesCustomer() {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        Customer saved = customerRepository.save(customer);
        Long id = saved.getId();
        
        customerRepository.delete(saved);
        
        Optional<Customer> found = customerRepository.findById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindAll_ReturnsAllCustomers() {
        Customer customer1 = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        Customer customer2 = new Customer("Luigi Verdi", "Via Garibaldi 2", "Roma", "06-7654321", "luigi@email.com");
        
        customerRepository.save(customer1);
        customerRepository.save(customer2);
        
        assertEquals(2, customerRepository.findAll().size());
    }
}
