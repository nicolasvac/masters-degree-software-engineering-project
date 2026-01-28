package it.univr.track.repository;

import it.univr.track.entity.*;
import it.univr.track.entity.enumeration.ShipmentStatus;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Test unitari per ShipmentProductRepository.
 * Verifica le operazioni CRUD e le query custom.
 */
@RunWith(SpringRunner.class)
@DataJpaTest
public class ShipmentProductRepositoryTest {

    @Autowired
    private ShipmentProductRepository shipmentProductRepository;

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    private Customer testCustomer;
    private Product testProduct;
    private Shipment testShipment;

    @Before
    public void setUp() {
        testCustomer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        testCustomer = customerRepository.save(testCustomer);

        testProduct = new Product("PROD001", "Laptop", "Computer portatile");
        testProduct = productRepository.save(testProduct);

        testShipment = new Shipment(testCustomer, "Via Garibaldi 25", LocalDate.now().plusDays(1), "Note test");
        testShipment.setStatus(ShipmentStatus.TO_DELIVER);
        testShipment = shipmentRepository.save(testShipment);
    }

    @Test
    public void testSave_WithValidShipmentProduct_SavesSuccessfully() {
        ShipmentProduct shipmentProduct = new ShipmentProduct(testShipment, testProduct, 2);
        
        ShipmentProduct saved = shipmentProductRepository.save(shipmentProduct);
        
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals(2, saved.getQuantity().intValue());
        assertEquals(testShipment.getId(), saved.getShipment().getId());
        assertEquals(testProduct.getId(), saved.getProduct().getId());
    }

    @Test
    public void testFindById_WhenExists_ReturnsShipmentProduct() {
        ShipmentProduct shipmentProduct = new ShipmentProduct(testShipment, testProduct, 2);
        ShipmentProduct saved = shipmentProductRepository.save(shipmentProduct);
        
        assertTrue(shipmentProductRepository.findById(saved.getId()).isPresent());
        ShipmentProduct found = shipmentProductRepository.findById(saved.getId()).get();
        
        assertEquals(2, found.getQuantity().intValue());
    }

    @Test
    public void testFindByShipmentId_WhenExists_ReturnsShipmentProducts() {
        ShipmentProduct shipmentProduct1 = new ShipmentProduct(testShipment, testProduct, 2);
        shipmentProductRepository.save(shipmentProduct1);

        Product product2 = new Product("PROD002", "Mouse", "Mouse ottico");
        product2 = productRepository.save(product2);
        ShipmentProduct shipmentProduct2 = new ShipmentProduct(testShipment, product2, 1);
        shipmentProductRepository.save(shipmentProduct2);
        
        List<ShipmentProduct> found = shipmentProductRepository.findByShipmentId(testShipment.getId());
        
        assertEquals(2, found.size());
    }

    @Test
    public void testFindByShipmentId_WhenNotExists_ReturnsEmpty() {
        List<ShipmentProduct> found = shipmentProductRepository.findByShipmentId(999L);
        
        assertTrue(found.isEmpty());
    }

    @Test
    public void testFindByShipmentId_WithMultipleShipments_ReturnsOnlyCorrectShipmentProducts() {
        Customer customer2 = new Customer("Luigi Verdi", "Via Garibaldi 2", "Roma", "06-7654321", "luigi@email.com");
        customer2 = customerRepository.save(customer2);
        
        Shipment shipment2 = new Shipment(customer2, "Via Test 1", LocalDate.now().plusDays(2), null);
        shipment2.setStatus(ShipmentStatus.TO_DELIVER);
        shipment2 = shipmentRepository.save(shipment2);

        ShipmentProduct sp1 = new ShipmentProduct(testShipment, testProduct, 2);
        shipmentProductRepository.save(sp1);

        ShipmentProduct sp2 = new ShipmentProduct(shipment2, testProduct, 1);
        shipmentProductRepository.save(sp2);
        
        List<ShipmentProduct> found = shipmentProductRepository.findByShipmentId(testShipment.getId());
        
        assertEquals(1, found.size());
        assertEquals(testShipment.getId(), found.get(0).getShipment().getId());
    }

    @Test
    public void testDelete_RemovesShipmentProduct() {
        ShipmentProduct shipmentProduct = new ShipmentProduct(testShipment, testProduct, 2);
        ShipmentProduct saved = shipmentProductRepository.save(shipmentProduct);
        Long id = saved.getId();
        
        shipmentProductRepository.delete(saved);
        
        assertFalse(shipmentProductRepository.findById(id).isPresent());
    }
}
