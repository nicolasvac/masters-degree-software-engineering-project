package it.univr.track.entity;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per ShipmentProduct entity.
 * Verifica costruttori, getter, setter, relazioni e ereditarietà da AbstractEntity.
 */
public class ShipmentProductTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyShipmentProduct() {
        ShipmentProduct shipmentProduct = new ShipmentProduct();
        
        assertNotNull(shipmentProduct);
        assertNull(shipmentProduct.getId());
        assertNull(shipmentProduct.getShipment());
        assertNull(shipmentProduct.getProduct());
        assertNull(shipmentProduct.getQuantity());
    }

    @Test
    public void testConstructor_SetsAllFields() {
        Shipment shipment = new Shipment("Via Roma 1");
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        Integer quantity = 2;
        
        ShipmentProduct shipmentProduct = new ShipmentProduct(shipment, product, quantity);
        
        assertEquals(shipment, shipmentProduct.getShipment());
        assertEquals(product, shipmentProduct.getProduct());
        assertEquals(quantity, shipmentProduct.getQuantity());
    }

    @Test
    public void testSetters_UpdateFields() {
        ShipmentProduct shipmentProduct = new ShipmentProduct();
        Shipment shipment = new Shipment("Via Roma 1");
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        
        shipmentProduct.setShipment(shipment);
        shipmentProduct.setProduct(product);
        shipmentProduct.setQuantity(3);
        
        assertEquals(shipment, shipmentProduct.getShipment());
        assertEquals(product, shipmentProduct.getProduct());
        assertEquals(3, shipmentProduct.getQuantity().intValue());
    }

    @Test
    public void testExtendsAbstractEntity() {
        Shipment shipment = new Shipment("Via Roma 1");
        Product product = new Product("PROD001", "Laptop", "Computer portatile");
        ShipmentProduct shipmentProduct = new ShipmentProduct(shipment, product, 2);
        
        assertTrue(shipmentProduct instanceof AbstractEntity);
    }
}
