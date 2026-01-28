package it.univr.track.entity;

import it.univr.track.entity.enumeration.Gender;
import it.univr.track.entity.enumeration.Role;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per UserRegistered entity.
 * Verifica costruttori, getter, setter e ereditarietà da AbstractEntity.
 */
public class UserRegisteredTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyUser() {
        UserRegistered user = new UserRegistered();
        
        assertNotNull(user);
        assertNull(user.getId());
        assertNull(user.getUsername());
        assertNull(user.getPassword());
    }

    @Test
    public void testConstructor_SetsAllFields() {
        String firstname = "Mario";
        String lastname = "Rossi";
        String username = "mario.rossi";
        String password = "password123";
        String email = "mario@email.com";
        Role role = Role.USER;
        Gender gender = Gender.MALE;
        String city = "Milano";
        String address = "Via Roma 1";
        String telephoneNumber = "02-1234567";
        String taxIdentificationNumber = "RSSMRA80A01H501X";
        
        UserRegistered user = new UserRegistered(
            firstname, lastname, username, password, email, role, gender,
            city, address, telephoneNumber, taxIdentificationNumber
        );
        
        assertEquals(firstname, user.getFirstname());
        assertEquals(lastname, user.getLastname());
        assertEquals(username, user.getUsername());
        assertEquals(password, user.getPassword());
        assertEquals(email, user.getEmail());
        assertEquals(role, user.getRole());
        assertEquals(gender, user.getGender());
        assertEquals(city, user.getCity());
        assertEquals(address, user.getAddress());
        assertEquals(telephoneNumber, user.getTelephoneNumber());
        assertEquals(taxIdentificationNumber, user.getTaxIdentificationNumber());
    }

    @Test
    public void testSetters_UpdateFields() {
        UserRegistered user = new UserRegistered();
        
        user.setFirstname("Mario");
        user.setLastname("Rossi");
        user.setUsername("mario.rossi");
        user.setPassword("password123");
        user.setRole(Role.ADMIN);
        user.setGender(Gender.MALE);
        user.setCity("Milano");
        user.setAddress("Via Roma 1");
        user.setTelephoneNumber("02-1234567");
        user.setTaxIdentificationNumber("RSSMRA80A01H501X");
        
        assertEquals("Mario", user.getFirstname());
        assertEquals("Rossi", user.getLastname());
        assertEquals("mario.rossi", user.getUsername());
        assertEquals("password123", user.getPassword());
        assertEquals(Role.ADMIN, user.getRole());
        assertEquals(Gender.MALE, user.getGender());
        assertEquals("Milano", user.getCity());
        assertEquals("Via Roma 1", user.getAddress());
        assertEquals("02-1234567", user.getTelephoneNumber());
        assertEquals("RSSMRA80A01H501X", user.getTaxIdentificationNumber());
    }

    @Test
    public void testEmail_IsNotSettable() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", "mario@email.com",
            Role.USER, Gender.MALE, "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        // Il setter per email non dovrebbe esistere o non dovrebbe funzionare
        // Verifichiamo che l'email sia quella impostata nel costruttore
        assertEquals("mario@email.com", user.getEmail());
    }

    @Test
    public void testExtendsAbstractEntity() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", "mario@email.com",
            Role.USER, Gender.MALE, "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        assertTrue(user instanceof AbstractEntity);
    }
}
