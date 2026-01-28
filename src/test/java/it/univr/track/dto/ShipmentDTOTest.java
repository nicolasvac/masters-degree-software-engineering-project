package it.univr.track.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.Assert.*;

/**
 * Test unitari per ShipmentDTO.
 * Verifica costruttori, getter, setter, equals, hashCode, toString e validazioni.
 */
public class ShipmentDTOTest {

    private Validator validator;

    @Before
    public void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testNoArgsConstructor_CreatesEmptyDTO() {
        ShipmentDTO dto = new ShipmentDTO();
        
        assertNotNull(dto);
        assertNull(dto.getCustomerId());
        assertNull(dto.getDestinationAddress());
    }

    @Test
    public void testAllArgsConstructor_SetsAllFields() {
        Long customerId = 1L;
        String destinationAddress = "Via Roma 1";
        LocalDate scheduledDate = LocalDate.now().plusDays(1);
        String notes = "Test notes";
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        
        ShipmentDTO dto = new ShipmentDTO(customerId, destinationAddress, scheduledDate, notes, products);
        
        assertEquals(customerId, dto.getCustomerId());
        assertEquals(destinationAddress, dto.getDestinationAddress());
        assertEquals(scheduledDate, dto.getScheduledDate());
        assertEquals(notes, dto.getNotes());
        assertEquals(products, dto.getProducts());
    }

    @Test
    public void testSetters_UpdateFields() {
        ShipmentDTO dto = new ShipmentDTO();
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        
        dto.setCustomerId(1L);
        dto.setDestinationAddress("Via Roma 1");
        dto.setScheduledDate(LocalDate.now().plusDays(1));
        dto.setNotes("Test notes");
        dto.setProducts(products);
        
        assertEquals(1L, dto.getCustomerId().longValue());
        assertEquals("Via Roma 1", dto.getDestinationAddress());
        assertNotNull(dto.getScheduledDate());
        assertEquals("Test notes", dto.getNotes());
        assertEquals(products, dto.getProducts());
    }

    @Test
    public void testValidation_ValidDTO_Passes() {
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        
        ShipmentDTO dto = new ShipmentDTO(
            1L, 
            "Via Roma 1", 
            LocalDate.now().plusDays(1), 
            "Test notes", 
            products
        );
        
        Set<ConstraintViolation<ShipmentDTO>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    public void testValidation_NullCustomerId_Fails() {
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        
        ShipmentDTO dto = new ShipmentDTO(
            null, 
            "Via Roma 1", 
            LocalDate.now().plusDays(1), 
            "Test notes", 
            products
        );
        
        Set<ConstraintViolation<ShipmentDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("customerId è obbligatorio")));
    }

    @Test
    public void testValidation_NegativeCustomerId_Fails() {
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        
        ShipmentDTO dto = new ShipmentDTO(
            -1L, 
            "Via Roma 1", 
            LocalDate.now().plusDays(1), 
            "Test notes", 
            products
        );
        
        Set<ConstraintViolation<ShipmentDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("customerId deve essere un numero positivo")));
    }

    @Test
    public void testValidation_BlankDestinationAddress_Fails() {
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        
        ShipmentDTO dto = new ShipmentDTO(
            1L, 
            "   ", 
            LocalDate.now().plusDays(1), 
            "Test notes", 
            products
        );
        
        Set<ConstraintViolation<ShipmentDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("destinationAddress è obbligatorio")));
    }

    @Test
    public void testValidation_NullScheduledDate_Fails() {
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        
        ShipmentDTO dto = new ShipmentDTO(
            1L, 
            "Via Roma 1", 
            null, 
            "Test notes", 
            products
        );
        
        Set<ConstraintViolation<ShipmentDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("scheduledDate è obbligatorio")));
    }

    @Test
    public void testValidation_PastScheduledDate_Fails() {
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        
        ShipmentDTO dto = new ShipmentDTO(
            1L, 
            "Via Roma 1", 
            LocalDate.now().minusDays(1), 
            "Test notes", 
            products
        );
        
        Set<ConstraintViolation<ShipmentDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("La data prevista non può essere nel passato")));
    }

    @Test
    public void testValidation_NullProducts_Fails() {
        ShipmentDTO dto = new ShipmentDTO(
            1L, 
            "Via Roma 1", 
            LocalDate.now().plusDays(1), 
            "Test notes", 
            null
        );
        
        Set<ConstraintViolation<ShipmentDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("products è obbligatorio")));
    }

    @Test
    public void testValidation_EmptyProducts_Fails() {
        ShipmentDTO dto = new ShipmentDTO(
            1L, 
            "Via Roma 1", 
            LocalDate.now().plusDays(1), 
            "Test notes", 
            new HashMap<>()
        );
        
        Set<ConstraintViolation<ShipmentDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("Almeno un prodotto con quantità è obbligatorio")));
    }

    @Test
    public void testEquals_SameValues_ReturnsTrue() {
        Map<Long, Integer> products1 = new HashMap<>();
        products1.put(1L, 2);
        Map<Long, Integer> products2 = new HashMap<>();
        products2.put(1L, 2);
        
        ShipmentDTO dto1 = new ShipmentDTO(1L, "Via Roma 1", LocalDate.now().plusDays(1), "Test notes", products1);
        ShipmentDTO dto2 = new ShipmentDTO(1L, "Via Roma 1", LocalDate.now().plusDays(1), "Test notes", products2);
        
        assertEquals(dto1, dto2);
    }

    @Test
    public void testHashCode_SameValues_ReturnsSameHashCode() {
        Map<Long, Integer> products1 = new HashMap<>();
        products1.put(1L, 2);
        Map<Long, Integer> products2 = new HashMap<>();
        products2.put(1L, 2);
        
        ShipmentDTO dto1 = new ShipmentDTO(1L, "Via Roma 1", LocalDate.now().plusDays(1), "Test notes", products1);
        ShipmentDTO dto2 = new ShipmentDTO(1L, "Via Roma 1", LocalDate.now().plusDays(1), "Test notes", products2);
        
        assertEquals(dto1.hashCode(), dto2.hashCode());
    }

    @Test
    public void testToString_ContainsFields() {
        Map<Long, Integer> products = new HashMap<>();
        products.put(1L, 2);
        ShipmentDTO dto = new ShipmentDTO(1L, "Via Roma 1", LocalDate.now().plusDays(1), "Test notes", products);
        String toString = dto.toString();
        
        assertNotNull(toString);
        assertTrue(toString.contains("Via Roma 1"));
    }
}
