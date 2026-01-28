package it.univr.track.service;

import it.univr.track.entity.*;
import it.univr.track.entity.enumeration.DeviceStatus;
import it.univr.track.entity.enumeration.ShipmentStatus;
import it.univr.track.exception.*;
import it.univr.track.repository.*;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.*;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class ShipmentServiceTest {

    @Mock
    private ShipmentRepository shipmentRepository;

    @Mock
    private DeviceMockService deviceMockService;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ShipmentProductRepository shipmentProductRepository;

    @InjectMocks
    private ShipmentService shipmentService;

    private Customer testCustomer;
    private Product testProduct;
    private Shipment testShipment;
    private Device testDevice;

    @Before
    public void setUp() throws Exception {
        testCustomer = new Customer("Mario Rossi", "Via Roma 1", "Milano", "02-1234567", "mario@email.it");
        setEntityId(testCustomer, 1L);

        testProduct = new Product("PROD001", "Laptop", "Computer portatile");
        setEntityId(testProduct, 1L);

        testShipment = new Shipment(testCustomer, "Via Garibaldi 25", LocalDate.now().plusDays(1), "Note test");
        setEntityId(testShipment, 1L);
        testShipment.setStatus(ShipmentStatus.TO_DELIVER);

        testDevice = new Device(DeviceStatus.READY);
        setEntityId(testDevice, 1L);
    }

    private void setEntityId(AbstractEntity entity, Long id) throws Exception {
        Field idField = AbstractEntity.class.getDeclaredField("id");
        idField.setAccessible(true);
        idField.set(entity, id);
    }

    // ========== Test createShipment (simple version) ==========

    @Test
    public void testCreateShipment_WithDestinationAddress_CreatesShipment() {
        String destinationAddress = "Via Roma 1";
        Shipment shipment = new Shipment(destinationAddress);
        
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(shipment);

        Shipment result = shipmentService.createShipment(destinationAddress);

        assertNotNull(result);
        assertEquals(destinationAddress, result.getDestinationAddress());
        verify(shipmentRepository, times(1)).save(any(Shipment.class));
    }

    // ========== Test createShipment (full version) ==========

    @Test
    public void testCreateShipment_WithValidData_CreatesShipment() {
        Long customerId = 1L;
        String destinationAddress = "Via Roma 1";
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        String notes = "Test notes";
        Map<Long, Integer> productQuantities = new HashMap<>();
        productQuantities.put(1L, 2);

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(testCustomer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);
        when(shipmentProductRepository.save(any(ShipmentProduct.class))).thenReturn(new ShipmentProduct(testShipment, testProduct, 2));

        Shipment result = shipmentService.createShipment(customerId, destinationAddress, scheduledDate, notes, productQuantities);

        assertNotNull(result);
        assertEquals(ShipmentStatus.TO_DELIVER, result.getStatus());
        verify(customerRepository, times(1)).findById(customerId);
        verify(productRepository, times(1)).findById(1L);
        verify(shipmentRepository, times(1)).save(any(Shipment.class));
        verify(shipmentProductRepository, times(1)).save(any(ShipmentProduct.class));
    }

    @Test(expected = CustomerNotFoundException.class)
    public void testCreateShipment_WhenCustomerNotFound_ThrowsException() {
        Long customerId = 999L;
        String destinationAddress = "Via Roma 1";
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        String notes = "Test notes";
        Map<Long, Integer> productQuantities = new HashMap<>();

        when(customerRepository.findById(customerId)).thenReturn(Optional.empty());

        shipmentService.createShipment(customerId, destinationAddress, scheduledDate, notes, productQuantities);
    }

    @Test(expected = ProductNotFoundException.class)
    public void testCreateShipment_WhenProductNotFound_ThrowsException() {
        Long customerId = 1L;
        String destinationAddress = "Via Roma 1";
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        String notes = "Test notes";
        Map<Long, Integer> productQuantities = new HashMap<>();
        productQuantities.put(999L, 2);

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(testCustomer));
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        shipmentService.createShipment(customerId, destinationAddress, scheduledDate, notes, productQuantities);
    }

    @Test(expected = InvalidDataException.class)
    public void testCreateShipment_WhenQuantityIsZero_ThrowsException() {
        Long customerId = 1L;
        String destinationAddress = "Via Roma 1";
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        String notes = "Test notes";
        Map<Long, Integer> productQuantities = new HashMap<>();
        productQuantities.put(1L, 0);

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(testCustomer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        shipmentService.createShipment(customerId, destinationAddress, scheduledDate, notes, productQuantities);
    }

    @Test(expected = InvalidDataException.class)
    public void testCreateShipment_WhenQuantityIsNegative_ThrowsException() {
        Long customerId = 1L;
        String destinationAddress = "Via Roma 1";
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        String notes = "Test notes";
        Map<Long, Integer> productQuantities = new HashMap<>();
        productQuantities.put(1L, -1);

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(testCustomer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        shipmentService.createShipment(customerId, destinationAddress, scheduledDate, notes, productQuantities);
    }

    @Test(expected = InvalidDataException.class)
    public void testCreateShipment_WhenQuantityIsNull_ThrowsException() {
        Long customerId = 1L;
        String destinationAddress = "Via Roma 1";
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        String notes = "Test notes";
        Map<Long, Integer> productQuantities = new HashMap<>();
        productQuantities.put(1L, null);

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(testCustomer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        shipmentService.createShipment(customerId, destinationAddress, scheduledDate, notes, productQuantities);
    }

    // ========== Test allocateDevice ==========

    @Test
    public void testAllocateDevice_WithValidDevice_AllocatesDevice() {
        Long shipmentId = 1L;
        Long deviceId = 1L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(testDevice);
        when(deviceMockService.saveDevice(any(Device.class))).thenReturn(testDevice);
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);

        Shipment result = shipmentService.allocateDevice(shipmentId, deviceId);

        assertNotNull(result);
        assertTrue(result.getTrackingActive());
        assertEquals(DeviceStatus.IN_USE, testDevice.getStatus());
        assertEquals(testShipment, testDevice.getShipment());
        verify(deviceMockService, times(1)).getDeviceById(deviceId);
        verify(deviceMockService, times(1)).saveDevice(any(Device.class));
        verify(shipmentRepository, times(1)).save(any(Shipment.class));
    }

    @Test
    public void testAllocateDevice_WhenReplacingDevice_DeallocatesOldDevice() throws Exception {
        Long shipmentId = 1L;
        Long oldDeviceId = 1L;
        Long newDeviceId = 2L;

        Device oldDevice = new Device(DeviceStatus.IN_USE);
        setEntityId(oldDevice, oldDeviceId);
        oldDevice.setShipment(testShipment);
        testShipment.getDevices().add(oldDevice);

        Device newDevice = new Device(DeviceStatus.READY);
        setEntityId(newDevice, newDeviceId);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(newDeviceId)).thenReturn(newDevice);
        when(deviceMockService.saveDevice(any(Device.class))).thenReturn(newDevice);
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);

        Shipment result = shipmentService.allocateDevice(shipmentId, newDeviceId);

        assertNotNull(result);
        assertEquals(DeviceStatus.READY, oldDevice.getStatus());
        assertNull(oldDevice.getShipment());
        assertEquals(DeviceStatus.IN_USE, newDevice.getStatus());
        verify(deviceMockService, times(2)).saveDevice(any(Device.class)); // old device + new device
    }

    @Test(expected = ShipmentNotFoundException.class)
    public void testAllocateDevice_WhenShipmentNotFound_ThrowsException() {
        Long shipmentId = 999L;
        Long deviceId = 1L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.empty());

        shipmentService.allocateDevice(shipmentId, deviceId);
    }

    @Test(expected = DeviceNotFoundException.class)
    public void testAllocateDevice_WhenDeviceNotFound_ThrowsException() {
        Long shipmentId = 1L;
        Long deviceId = 999L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(null);

        shipmentService.allocateDevice(shipmentId, deviceId);
    }

    @Test(expected = DeviceNotAvailableException.class)
    public void testAllocateDevice_WhenDeviceNotReady_ThrowsException() throws Exception {
        Long shipmentId = 1L;
        Long deviceId = 1L;

        Device deviceInUse = new Device(DeviceStatus.IN_USE);
        setEntityId(deviceInUse, deviceId);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(deviceInUse);

        shipmentService.allocateDevice(shipmentId, deviceId);
    }

    @Test(expected = DeviceAlreadyAllocatedException.class)
    public void testAllocateDevice_WhenDeviceAlreadyAllocatedToAnotherShipment_ThrowsException() throws Exception {
        Long shipmentId = 1L;
        Long deviceId = 1L;

        Shipment otherShipment = new Shipment(testCustomer, "Other address", LocalDate.now(), null);
        setEntityId(otherShipment, 2L);
        testDevice.setShipment(otherShipment);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(testDevice);

        shipmentService.allocateDevice(shipmentId, deviceId);
    }

    @Test
    public void testAllocateDevice_WhenSuccessful_ActivatesTracking() {
        Long shipmentId = 1L;
        Long deviceId = 1L;

        testShipment.setTrackingActive(false);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(testDevice);
        when(deviceMockService.saveDevice(any(Device.class))).thenReturn(testDevice);
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);

        Shipment result = shipmentService.allocateDevice(shipmentId, deviceId);

        assertTrue(result.getTrackingActive());
    }

    // ========== Test deallocateDevice ==========

    @Test
    public void testDeallocateDevice_WithValidDevice_DeallocatesDevice() {
        Long shipmentId = 1L;
        Long deviceId = 1L;

        testDevice.setShipment(testShipment);
        testDevice.setStatus(DeviceStatus.IN_USE);
        testShipment.getDevices().add(testDevice);
        testShipment.setTrackingActive(true);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(testDevice);
        when(deviceMockService.saveDevice(any(Device.class))).thenReturn(testDevice);
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);

        Shipment result = shipmentService.deallocateDevice(shipmentId, deviceId);

        assertNotNull(result);
        assertFalse(result.getTrackingActive());
        assertEquals(DeviceStatus.READY, testDevice.getStatus());
        assertNull(testDevice.getShipment());
        verify(deviceMockService, times(1)).saveDevice(any(Device.class));
        verify(shipmentRepository, times(1)).save(any(Shipment.class));
    }

    @Test(expected = ShipmentNotFoundException.class)
    public void testDeallocateDevice_WhenShipmentNotFound_ThrowsException() {
        Long shipmentId = 999L;
        Long deviceId = 1L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.empty());

        shipmentService.deallocateDevice(shipmentId, deviceId);
    }

    @Test(expected = DeviceNotFoundException.class)
    public void testDeallocateDevice_WhenDeviceNotFound_ThrowsException() {
        Long shipmentId = 1L;
        Long deviceId = 999L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(null);

        shipmentService.deallocateDevice(shipmentId, deviceId);
    }

    @Test(expected = DeviceNotAllocatedToShipmentException.class)
    public void testDeallocateDevice_WhenDeviceNotAllocatedToShipment_ThrowsException() throws Exception {
        Long shipmentId = 1L;
        Long deviceId = 1L;

        Shipment otherShipment = new Shipment(testCustomer, "Other address", LocalDate.now(), null);
        setEntityId(otherShipment, 2L);
        testDevice.setShipment(otherShipment);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(testDevice);

        shipmentService.deallocateDevice(shipmentId, deviceId);
    }

    @Test
    public void testDeallocateDevice_WhenSuccessful_DeactivatesTracking() {
        Long shipmentId = 1L;
        Long deviceId = 1L;

        testDevice.setShipment(testShipment);
        testDevice.setStatus(DeviceStatus.IN_USE);
        testShipment.getDevices().add(testDevice);
        testShipment.setTrackingActive(true);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.getDeviceById(deviceId)).thenReturn(testDevice);
        when(deviceMockService.saveDevice(any(Device.class))).thenReturn(testDevice);
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);

        Shipment result = shipmentService.deallocateDevice(shipmentId, deviceId);

        assertFalse(result.getTrackingActive());
    }

    // ========== Test markAsDelivered ==========

    @Test
    public void testMarkAsDelivered_WithValidShipment_MarksAsDelivered() {
        Long shipmentId = 1L;

        testShipment.setStatus(ShipmentStatus.TO_DELIVER);
        testShipment.setTrackingActive(true);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);

        Shipment result = shipmentService.markAsDelivered(shipmentId);

        assertNotNull(result);
        assertEquals(ShipmentStatus.DELIVERED, result.getStatus());
        assertNotNull(result.getDeliveryDate());
        assertFalse(result.getTrackingActive());
        verify(shipmentRepository, times(1)).save(any(Shipment.class));
    }

    @Test
    public void testMarkAsDelivered_WhenHasDevice_DecommissionsDevice() {
        Long shipmentId = 1L;

        testDevice.setShipment(testShipment);
        testDevice.setStatus(DeviceStatus.IN_USE);
        testShipment.getDevices().add(testDevice);
        testShipment.setStatus(ShipmentStatus.TO_DELIVER);
        testShipment.setTrackingActive(true);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.saveDevice(any(Device.class))).thenReturn(testDevice);
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);

        Shipment result = shipmentService.markAsDelivered(shipmentId);

        assertEquals(ShipmentStatus.DELIVERED, result.getStatus());
        assertEquals(DeviceStatus.READY, testDevice.getStatus());
        assertNull(testDevice.getShipment());
        assertTrue(result.getDevices().isEmpty());
        verify(deviceMockService, times(1)).saveDevice(any(Device.class));
    }

    @Test(expected = ShipmentNotFoundException.class)
    public void testMarkAsDelivered_WhenShipmentNotFound_ThrowsException() {
        Long shipmentId = 999L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.empty());

        shipmentService.markAsDelivered(shipmentId);
    }

    @Test(expected = ShipmentAlreadyDeliveredException.class)
    public void testMarkAsDelivered_WhenAlreadyDelivered_ThrowsException() {
        Long shipmentId = 1L;

        testShipment.setStatus(ShipmentStatus.DELIVERED);
        testShipment.setDeliveryDate(LocalDate.now());

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));

        shipmentService.markAsDelivered(shipmentId);
    }

    // ========== Test updateShipment ==========

    @Test
    public void testUpdateShipment_WithValidData_UpdatesShipment() {
        Long shipmentId = 1L;
        String newAddress = "New Address 123";

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(shipmentRepository.save(any(Shipment.class))).thenReturn(testShipment);

        Shipment result = shipmentService.updateShipment(shipmentId, newAddress);

        assertNotNull(result);
        assertEquals(newAddress, result.getDestinationAddress());
        verify(shipmentRepository, times(1)).findById(shipmentId);
        verify(shipmentRepository, times(1)).save(any(Shipment.class));
    }

    @Test(expected = ShipmentNotFoundException.class)
    public void testUpdateShipment_WhenShipmentNotFound_ThrowsException() {
        Long shipmentId = 999L;
        String newAddress = "New Address 123";

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.empty());

        shipmentService.updateShipment(shipmentId, newAddress);
    }

    // ========== Test deleteShipment ==========

    @Test
    public void testDeleteShipment_WithValidShipment_DeletesShipment() {
        Long shipmentId = 1L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        doNothing().when(shipmentRepository).deleteById(shipmentId);

        shipmentService.deleteShipment(shipmentId);

        verify(shipmentRepository, times(1)).findById(shipmentId);
        verify(shipmentRepository, times(1)).deleteById(shipmentId);
    }

    @Test
    public void testDeleteShipment_WhenHasDevices_DeallocatesDevices() throws Exception {
        Long shipmentId = 1L;

        Device device1 = new Device(DeviceStatus.IN_USE);
        setEntityId(device1, 1L);
        device1.setShipment(testShipment);
        Device device2 = new Device(DeviceStatus.IN_USE);
        setEntityId(device2, 2L);
        device2.setShipment(testShipment);
        testShipment.getDevices().add(device1);
        testShipment.getDevices().add(device2);

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));
        when(deviceMockService.saveDevice(any(Device.class))).thenReturn(device1);
        doNothing().when(shipmentRepository).deleteById(shipmentId);

        shipmentService.deleteShipment(shipmentId);

        assertNull(device1.getShipment());
        assertNull(device2.getShipment());
        verify(deviceMockService, times(2)).saveDevice(any(Device.class));
        verify(shipmentRepository, times(1)).deleteById(shipmentId);
    }

    @Test(expected = ShipmentNotFoundException.class)
    public void testDeleteShipment_WhenShipmentNotFound_ThrowsException() {
        Long shipmentId = 999L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.empty());

        shipmentService.deleteShipment(shipmentId);
    }

    // ========== Test getShipmentById ==========

    @Test
    public void testGetShipmentById_WhenExists_ReturnsShipment() {
        Long shipmentId = 1L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.of(testShipment));

        Optional<Shipment> result = shipmentService.getShipmentById(shipmentId);

        assertTrue(result.isPresent());
        assertEquals(testShipment, result.get());
        verify(shipmentRepository, times(1)).findById(shipmentId);
    }

    @Test
    public void testGetShipmentById_WhenNotExists_ReturnsEmpty() {
        Long shipmentId = 999L;

        when(shipmentRepository.findById(shipmentId)).thenReturn(Optional.empty());

        Optional<Shipment> result = shipmentService.getShipmentById(shipmentId);

        assertFalse(result.isPresent());
        verify(shipmentRepository, times(1)).findById(shipmentId);
    }
}
