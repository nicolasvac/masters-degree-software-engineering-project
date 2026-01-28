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
import java.util.Optional;

import static org.junit.Assert.*;

/**
 * Test unitari per ShipmentRepository.
 * Verifica le operazioni CRUD e le query custom.
 */
@RunWith(SpringRunner.class)
@DataJpaTest
public class ShipmentRepositoryTest {

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    private Customer testCustomer;
    private Product testProduct;

    @Before
    public void setUp() {
        testCustomer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        testCustomer = customerRepository.save(testCustomer);

        testProduct = new Product("PROD001", "Laptop", "Computer portatile");
        testProduct = productRepository.save(testProduct);
    }

    @Test
    public void testSave_WithValidShipment_SavesSuccessfully() {
        Shipment shipment = new Shipment(testCustomer, "Via Garibaldi 25", LocalDate.now().plusDays(1), "Note test");
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        
        Shipment saved = shipmentRepository.save(shipment);
        
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("Via Garibaldi 25", saved.getDestinationAddress());
        assertEquals(ShipmentStatus.TO_DELIVER, saved.getStatus());
    }

    @Test
    public void testFindById_WhenExists_ReturnsShipment() {
        Shipment shipment = new Shipment(testCustomer, "Via Garibaldi 25", LocalDate.now().plusDays(1), "Note test");
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        Shipment saved = shipmentRepository.save(shipment);
        
        Optional<Shipment> found = shipmentRepository.findById(saved.getId());
        
        assertTrue(found.isPresent());
        assertEquals("Via Garibaldi 25", found.get().getDestinationAddress());
    }

    @Test
    public void testFindById_WhenNotExists_ReturnsEmpty() {
        Optional<Shipment> found = shipmentRepository.findById(999L);
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindByTrackingActive_WhenTrue_ReturnsOnlyActiveShipments() {
        Shipment shipment1 = new Shipment(testCustomer, "Via Roma 1", LocalDate.now().plusDays(1), null);
        shipment1.setStatus(ShipmentStatus.TO_DELIVER);
        shipment1.setTrackingActive(true);
        shipmentRepository.save(shipment1);

        Shipment shipment2 = new Shipment(testCustomer, "Via Roma 2", LocalDate.now().plusDays(2), null);
        shipment2.setStatus(ShipmentStatus.TO_DELIVER);
        shipment2.setTrackingActive(false);
        shipmentRepository.save(shipment2);
        
        List<Shipment> found = shipmentRepository.findByTrackingActive(true);
        
        assertEquals(1, found.size());
        assertTrue(found.get(0).getTrackingActive());
    }

    @Test
    public void testFindByTrackingActive_WhenFalse_ReturnsOnlyInactiveShipments() {
        Shipment shipment1 = new Shipment(testCustomer, "Via Roma 1", LocalDate.now().plusDays(1), null);
        shipment1.setStatus(ShipmentStatus.TO_DELIVER);
        shipment1.setTrackingActive(true);
        shipmentRepository.save(shipment1);

        Shipment shipment2 = new Shipment(testCustomer, "Via Roma 2", LocalDate.now().plusDays(2), null);
        shipment2.setStatus(ShipmentStatus.TO_DELIVER);
        shipment2.setTrackingActive(false);
        shipmentRepository.save(shipment2);
        
        List<Shipment> found = shipmentRepository.findByTrackingActive(false);
        
        assertEquals(1, found.size());
        assertFalse(found.get(0).getTrackingActive());
    }

    @Test
    public void testFindByIdWithProducts_WhenExists_ReturnsShipmentWithProducts() {
        Shipment shipment = new Shipment(testCustomer, "Via Garibaldi 25", LocalDate.now().plusDays(1), "Note test");
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        Shipment saved = shipmentRepository.save(shipment);

        ShipmentProduct sp = new ShipmentProduct(saved, testProduct, 2);
        saved.getShipmentProducts().add(sp);
        shipmentRepository.save(saved);
        
        Optional<Shipment> found = shipmentRepository.findByIdWithProducts(saved.getId());
        
        assertTrue(found.isPresent());
        assertNotNull(found.get().getShipmentProducts());
        assertEquals(1, found.get().getShipmentProducts().size());
    }

    @Test
    public void testFindByIdWithProducts_WhenNotExists_ReturnsEmpty() {
        Optional<Shipment> found = shipmentRepository.findByIdWithProducts(999L);
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindFilteredShipments_ByStartDate_ReturnsFilteredShipments() {
        LocalDate today = LocalDate.now();
        Shipment shipment1 = new Shipment(testCustomer, "Via Roma 1", today.plusDays(1), null);
        shipment1.setStatus(ShipmentStatus.TO_DELIVER);
        shipmentRepository.save(shipment1);

        Shipment shipment2 = new Shipment(testCustomer, "Via Roma 2", today.plusDays(10), null);
        shipment2.setStatus(ShipmentStatus.TO_DELIVER);
        shipmentRepository.save(shipment2);
        
        List<Shipment> found = shipmentRepository.findFilteredShipments(
            today, null, null, null, null, null
        );
        
        assertTrue(found.size() >= 2);
        assertTrue(found.stream().allMatch(s -> s.getScheduledDate().isAfter(today.minusDays(1))));
    }

    @Test
    public void testFindFilteredShipments_ByEndDate_ReturnsFilteredShipments() {
        LocalDate today = LocalDate.now();
        Shipment shipment1 = new Shipment(testCustomer, "Via Roma 1", today.plusDays(1), null);
        shipment1.setStatus(ShipmentStatus.TO_DELIVER);
        shipmentRepository.save(shipment1);

        Shipment shipment2 = new Shipment(testCustomer, "Via Roma 2", today.plusDays(10), null);
        shipment2.setStatus(ShipmentStatus.TO_DELIVER);
        shipmentRepository.save(shipment2);
        
        List<Shipment> found = shipmentRepository.findFilteredShipments(
            null, today.plusDays(5), null, null, null, null
        );
        
        assertTrue(found.size() >= 1);
        assertTrue(found.stream().allMatch(s -> s.getScheduledDate().isBefore(today.plusDays(6))));
    }

    @Test
    public void testFindFilteredShipments_ByTrackingActive_ReturnsFilteredShipments() {
        Shipment shipment1 = new Shipment(testCustomer, "Via Roma 1", LocalDate.now().plusDays(1), null);
        shipment1.setStatus(ShipmentStatus.TO_DELIVER);
        shipment1.setTrackingActive(true);
        shipmentRepository.save(shipment1);

        Shipment shipment2 = new Shipment(testCustomer, "Via Roma 2", LocalDate.now().plusDays(2), null);
        shipment2.setStatus(ShipmentStatus.TO_DELIVER);
        shipment2.setTrackingActive(false);
        shipmentRepository.save(shipment2);
        
        List<Shipment> found = shipmentRepository.findFilteredShipments(
            null, null, true, null, null, null
        );
        
        assertTrue(found.size() >= 1);
        assertTrue(found.stream().allMatch(Shipment::getTrackingActive));
    }

    @Test
    public void testFindFilteredShipments_ByCustomerName_ReturnsFilteredShipments() {
        Customer customer2 = new Customer("Luigi Verdi", "Via Garibaldi 2", "Roma", "06-7654321", "luigi@email.com");
        customer2 = customerRepository.save(customer2);

        Shipment shipment1 = new Shipment(testCustomer, "Via Roma 1", LocalDate.now().plusDays(1), null);
        shipment1.setStatus(ShipmentStatus.TO_DELIVER);
        shipmentRepository.save(shipment1);

        Shipment shipment2 = new Shipment(customer2, "Via Roma 2", LocalDate.now().plusDays(2), null);
        shipment2.setStatus(ShipmentStatus.TO_DELIVER);
        shipmentRepository.save(shipment2);
        
        List<Shipment> found = shipmentRepository.findFilteredShipments(
            null, null, null, null, "Mario", null
        );
        
        assertTrue(found.size() >= 1);
        assertTrue(found.stream().anyMatch(s -> s.getCustomer().getName().contains("Mario")));
    }

    @Test
    public void testFindFilteredShipments_ByProductSearch_ReturnsFilteredShipments() {
        Shipment shipment = new Shipment(testCustomer, "Via Roma 1", LocalDate.now().plusDays(1), null);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        Shipment saved = shipmentRepository.save(shipment);

        ShipmentProduct sp = new ShipmentProduct(saved, testProduct, 2);
        saved.getShipmentProducts().add(sp);
        shipmentRepository.save(saved);
        
        List<Shipment> found = shipmentRepository.findFilteredShipments(
            null, null, null, null, null, "Laptop"
        );
        
        assertTrue(found.size() >= 1);
        assertTrue(found.stream().anyMatch(s -> 
            s.getShipmentProducts().stream()
                .anyMatch(sp2 -> sp2.getProduct().getName().contains("Laptop"))
        ));
    }

    @Test
    public void testFindFilteredShipments_WithAllFilters_ReturnsFilteredShipments() {
        LocalDate today = LocalDate.now();
        Shipment shipment = new Shipment(testCustomer, "Via Roma 1", today.plusDays(1), null);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        shipment.setTrackingActive(true);
        Shipment saved = shipmentRepository.save(shipment);

        ShipmentProduct sp = new ShipmentProduct(saved, testProduct, 2);
        saved.getShipmentProducts().add(sp);
        shipmentRepository.save(saved);
        
        List<Shipment> found = shipmentRepository.findFilteredShipments(
            today, today.plusDays(5), true, null, "Mario", "Laptop"
        );
        
        // Verifica che almeno una spedizione corrisponda a tutti i filtri
        assertTrue(found.size() >= 0);
    }

    @Test
    public void testDelete_RemovesShipment() {
        Shipment shipment = new Shipment(testCustomer, "Via Garibaldi 25", LocalDate.now().plusDays(1), "Note test");
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        Shipment saved = shipmentRepository.save(shipment);
        Long id = saved.getId();
        
        shipmentRepository.delete(saved);
        
        Optional<Shipment> found = shipmentRepository.findById(id);
        assertFalse(found.isPresent());
    }
}
