package it.univr.track.mapper;

import it.univr.track.dto.*;
import it.univr.track.entity.*;
import it.univr.track.entity.enumeration.DeviceStatus;
import it.univr.track.entity.enumeration.ShipmentStatus;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Test unitari per ShipmentMapper.
 * Verifica il mapping da Entity a DTO e la gestione di casi edge (null, liste vuote, ecc.).
 */
public class ShipmentMapperTest {

    private ShipmentMapper mapper;

    @Before
    public void setUp() {
        mapper = new ShipmentMapper();
    }

    @Test
    public void testToDTO_WithNullShipment_ReturnsNull() {
        ShipmentResponseDTO result = mapper.toDTO(null);
        
        assertNull(result);
    }

    @Test
    public void testToDTO_WithCompleteShipment_MapsAllFields() throws Exception {
        // Crea entità di test
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        setEntityId(product, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), "Test notes");
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        shipment.setTrackingActive(true);
        shipment.setDeliveryDate(LocalDate.now());
        shipment.setCreatedAt(LocalDateTime.now().minusDays(1));
        shipment.setUpdatedAt(LocalDateTime.now());

        ShipmentProduct shipmentProduct = new ShipmentProduct(shipment, product, 2);
        setEntityId(shipmentProduct, 1L);
        shipment.getShipmentProducts().add(shipmentProduct);

        Device device = new Device(DeviceStatus.IN_USE);
        setEntityId(device, 1L);
        device.setShipment(shipment);
        shipment.getDevices().add(device);

        // Esegui il mapping
        ShipmentResponseDTO result = mapper.toDTO(shipment);

        // Verifica il mapping
        assertNotNull(result);
        assertEquals(shipment.getId(), result.getId());
        assertEquals("Via Garibaldi 25", result.getDestinationAddress());
        assertTrue(result.getTrackingActive());
        assertEquals(LocalDate.now().plusDays(1), result.getScheduledDate());
        assertEquals(LocalDate.now(), result.getDeliveryDate());
        assertEquals("Test notes", result.getNotes());
        assertEquals(ShipmentStatus.TO_DELIVER, result.getStatus());
        assertEquals(shipment.getCreatedAt(), result.getCreatedAt());
        assertEquals(shipment.getUpdatedAt(), result.getUpdatedAt());

        // Verifica customer
        assertNotNull(result.getCustomer());
        assertEquals(customer.getId(), result.getCustomer().getId());
        assertEquals("Mario Rossi", result.getCustomer().getName());
        assertEquals("Via Roma 1", result.getCustomer().getAddress());
        assertEquals("Milano", result.getCustomer().getCity());
        assertEquals("02-1234567", result.getCustomer().getTelephoneNumber());
        assertEquals("mario@email.com", result.getCustomer().getEmail());

        // Verifica shipmentProducts
        assertNotNull(result.getShipmentProducts());
        assertEquals(1, result.getShipmentProducts().size());
        ShipmentProductDTO spDTO = result.getShipmentProducts().get(0);
        assertNotNull(spDTO.getProduct());
        assertEquals(product.getId(), spDTO.getProduct().getId());
        assertEquals("PROD001", spDTO.getProduct().getCode());
        assertEquals("Laptop", spDTO.getProduct().getName());
        assertEquals("Computer portatile", spDTO.getProduct().getDescription());
        assertEquals(2, spDTO.getQuantity().intValue());

        // Verifica device
        assertNotNull(result.getDevice());
        assertEquals(device.getId(), result.getDevice().getId());
        assertEquals(DeviceStatus.IN_USE, result.getDevice().getStatus());
    }

    @Test
    public void testToDTO_WithNullCustomer_MapsCorrectly() throws Exception {
        Shipment shipment = new Shipment("Via Roma 1");
        setEntityId(shipment, 1L);
        shipment.setScheduledDate(LocalDate.now().plusDays(1));
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        shipment.setCustomer(null);

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNull(result.getCustomer());
    }

    @Test
    public void testToDTO_WithNullDevice_MapsCorrectly() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        shipment.getDevices().clear();

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNull(result.getDevice());
    }

    @Test
    public void testToDTO_WithNullShipmentProducts_MapsToEmptyList() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        shipment.getShipmentProducts().clear();

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNotNull(result.getShipmentProducts());
        assertTrue(result.getShipmentProducts().isEmpty());
    }

    @Test
    public void testToDTO_WithMultipleProducts_MapsAllProducts() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Product product1 = new Product("PROD001", "Laptop", "Computer portatile");
        setEntityId(product1, 1L);
        Product product2 = new Product("PROD002", "Mouse", "Mouse ottico");
        setEntityId(product2, 2L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);

        ShipmentProduct sp1 = new ShipmentProduct(shipment, product1, 2);
        setEntityId(sp1, 1L);
        ShipmentProduct sp2 = new ShipmentProduct(shipment, product2, 1);
        setEntityId(sp2, 2L);
        shipment.getShipmentProducts().add(sp1);
        shipment.getShipmentProducts().add(sp2);

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNotNull(result.getShipmentProducts());
        assertEquals(2, result.getShipmentProducts().size());
        assertEquals("PROD001", result.getShipmentProducts().get(0).getProduct().getCode());
        assertEquals("PROD002", result.getShipmentProducts().get(1).getProduct().getCode());
    }

    @Test
    public void testToDTO_WithDeliveredStatus_MapsCorrectly() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.DELIVERED);
        shipment.setDeliveryDate(LocalDate.now());

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertEquals(ShipmentStatus.DELIVERED, result.getStatus());
        assertEquals(LocalDate.now(), result.getDeliveryDate());
    }

    @Test
    public void testToDTO_WithNullNotes_MapsCorrectly() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNull(result.getNotes());
    }

    @Test
    public void testToDTO_WithNullDeliveryDate_MapsCorrectly() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);
        shipment.setDeliveryDate(null);

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNull(result.getDeliveryDate());
    }

    @Test
    public void testToDTOList_WithNullList_ReturnsEmptyList() {
        List<ShipmentResponseDTO> result = mapper.toDTOList(null);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testToDTOList_WithEmptyList_ReturnsEmptyList() {
        List<Shipment> shipments = new ArrayList<>();
        List<ShipmentResponseDTO> result = mapper.toDTOList(shipments);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testToDTOList_WithMultipleShipments_MapsAll() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Shipment shipment1 = new Shipment(customer, "Via Roma 1", LocalDate.now().plusDays(1), "Note 1");
        setEntityId(shipment1, 1L);
        shipment1.setStatus(ShipmentStatus.TO_DELIVER);

        Shipment shipment2 = new Shipment(customer, "Via Roma 2", LocalDate.now().plusDays(2), "Note 2");
        setEntityId(shipment2, 2L);
        shipment2.setStatus(ShipmentStatus.DELIVERED);

        List<Shipment> shipments = new ArrayList<>();
        shipments.add(shipment1);
        shipments.add(shipment2);

        List<ShipmentResponseDTO> result = mapper.toDTOList(shipments);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(shipment1.getId(), result.get(0).getId());
        assertEquals("Via Roma 1", result.get(0).getDestinationAddress());
        assertEquals(shipment2.getId(), result.get(1).getId());
        assertEquals("Via Roma 2", result.get(1).getDestinationAddress());
    }

    @Test
    public void testToDTO_WithProductNullDescription_MapsCorrectly() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Product product = new Product("PROD001", "Laptop", null);
        setEntityId(product, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);

        ShipmentProduct shipmentProduct = new ShipmentProduct(shipment, product, 2);
        setEntityId(shipmentProduct, 1L);
        shipment.getShipmentProducts().add(shipmentProduct);

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNotNull(result.getShipmentProducts());
        assertEquals(1, result.getShipmentProducts().size());
        assertNull(result.getShipmentProducts().get(0).getProduct().getDescription());
    }

    @Test
    public void testToDTO_WithDeviceReadyStatus_MapsCorrectly() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.com");
        setEntityId(customer, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);

        Device device = new Device(DeviceStatus.READY);
        setEntityId(device, 1L);
        device.setShipment(shipment);
        shipment.getDevices().add(device);

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNotNull(result.getDevice());
        assertEquals(DeviceStatus.READY, result.getDevice().getStatus());
    }

    @Test
    public void testToDTO_WithCustomerNullFields_MapsCorrectly() throws Exception {
        Customer customer = new Customer("Mario Rossi", "Via Roma 1", null, null, null);
        setEntityId(customer, 1L);

        Shipment shipment = new Shipment(customer, "Via Garibaldi 25", LocalDate.now().plusDays(1), null);
        setEntityId(shipment, 1L);
        shipment.setStatus(ShipmentStatus.TO_DELIVER);

        ShipmentResponseDTO result = mapper.toDTO(shipment);

        assertNotNull(result);
        assertNotNull(result.getCustomer());
        assertEquals("Mario Rossi", result.getCustomer().getName());
        assertNull(result.getCustomer().getCity());
        assertNull(result.getCustomer().getTelephoneNumber());
        assertNull(result.getCustomer().getEmail());
    }

    /**
     * Helper method per impostare l'ID di un'entità usando reflection.
     */
    private void setEntityId(AbstractEntity entity, Long id) throws Exception {
        Field idField = AbstractEntity.class.getDeclaredField("id");
        idField.setAccessible(true);
        idField.set(entity, id);
    }
}
