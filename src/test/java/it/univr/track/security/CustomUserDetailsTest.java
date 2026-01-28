package it.univr.track.security;

import it.univr.track.entity.UserRegistered;
import it.univr.track.entity.enumeration.Gender;
import it.univr.track.entity.enumeration.Role;
import org.junit.Test;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

import static org.junit.Assert.*;

/**
 * Test unitari per CustomUserDetails.
 * Verifica che tutti i metodi dell'interfaccia UserDetails funzionino correttamente.
 */
public class CustomUserDetailsTest {

    @Test
    public void testCustomUserDetails_Constructor_SetsFieldsCorrectly() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        CustomUserDetails userDetails = new CustomUserDetails(user);
        
        assertEquals("mario.rossi", userDetails.getUsername());
        assertEquals("password123", userDetails.getPassword());
    }

    @Test
    public void testGetAuthorities_ReturnsRole() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.ADMIN, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        CustomUserDetails userDetails = new CustomUserDetails(user);
        Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
        
        assertNotNull(authorities);
        assertEquals(1, authorities.size());
        assertEquals("ADMIN", authorities.iterator().next().getAuthority());
    }

    @Test
    public void testGetAuthorities_WithUserRole_ReturnsUserRole() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        CustomUserDetails userDetails = new CustomUserDetails(user);
        Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
        
        assertNotNull(authorities);
        assertEquals(1, authorities.size());
        assertEquals("USER", authorities.iterator().next().getAuthority());
    }

    @Test
    public void testIsAccountNonExpired_ReturnsTrue() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        CustomUserDetails userDetails = new CustomUserDetails(user);
        
        assertTrue(userDetails.isAccountNonExpired());
    }

    @Test
    public void testIsAccountNonLocked_ReturnsTrue() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        CustomUserDetails userDetails = new CustomUserDetails(user);
        
        assertTrue(userDetails.isAccountNonLocked());
    }

    @Test
    public void testIsCredentialsNonExpired_ReturnsTrue() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        CustomUserDetails userDetails = new CustomUserDetails(user);
        
        assertTrue(userDetails.isCredentialsNonExpired());
    }

    @Test
    public void testIsEnabled_ReturnsTrue() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        CustomUserDetails userDetails = new CustomUserDetails(user);
        
        assertTrue(userDetails.isEnabled());
    }
}
