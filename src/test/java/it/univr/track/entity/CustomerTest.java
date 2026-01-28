package it.univr.track.entity;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per Customer entity.
 * Verifica costruttori, getter, setter e ereditarietà da AbstractEntity.
 */
public class CustomerTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyCustomer() {
        Customer customer = new Customer();
        
        assertNotNull(customer);
        assertNull(customer.getId());
        assertNull(customer.getName());
    }

    @Test
    public void testConstructor_SetsAllFields() {
        String name = "Mario Rossi";
        String address = "Via Roma 1";
        String city = "Milano";
        String telephoneNumber = "02-1234567";
        String email = "mario@email.com";
        
        Customer customer = new Customer(name, address, city, telephoneNumber, email);
        
        assertEquals(name, customer.getName());
        assertEquals(address, customer.getAddress());
        assertEquals(city, customer.getCity());
        assertEquals(telephoneNumber, customer.getTelephoneNumber());
        assertEquals(email, customer.getEmail());
    }

    @Test
    public void testSetters_UpdateFields() {
        Customer customer = new Customer();
        
        customer.setName("Mario Rossi");
        customer.setAddress("Via Roma 1");
        customer.setCity("Milano");
        customer.setTelephoneNumber("02-1234567");
        customer.setEmail("mario@email.com");
        
        assertEquals("Mario Rossi", customer.getName());
        assertEquals("Via Roma 1", customer.getAddress());
        assertEquals("Milano", customer.getCity());
        assertEquals("02-1234567", customer.getTelephoneNumber());
        assertEquals("mario@email.com", customer.getEmail());
    }

    @Test
    public void testExtendsAbstractEntity() {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        
        assertTrue(customer instanceof AbstractEntity);
    }
}
