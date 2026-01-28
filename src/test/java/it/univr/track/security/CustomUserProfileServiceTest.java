package it.univr.track.security;

import it.univr.track.entity.UserRegistered;
import it.univr.track.entity.enumeration.Gender;
import it.univr.track.entity.enumeration.Role;
import it.univr.track.repository.UserRepository;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * Test unitari per CustomUserProfileService.
 * Verifica che il servizio carichi correttamente gli utenti dal repository.
 */
@RunWith(MockitoJUnitRunner.class)
public class CustomUserProfileServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CustomUserProfileService userProfileService;

    private UserRegistered testUser;

    @Before
    public void setUp() {
        testUser = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
    }

    @Test
    public void testLoadUserByUsername_WhenUserExists_ReturnsUserDetails() {
        String username = "mario.rossi";
        
        when(userRepository.findByUsername(username)).thenReturn(Optional.of(testUser));
        
        UserDetails userDetails = userProfileService.loadUserByUsername(username);
        
        assertNotNull(userDetails);
        assertEquals(username, userDetails.getUsername());
        assertEquals("password123", userDetails.getPassword());
        assertTrue(userDetails.getAuthorities().stream()
            .anyMatch(auth -> auth.getAuthority().equals("USER")));
        
        verify(userRepository, times(1)).findByUsername(username);
    }

    @Test
    public void testLoadUserByUsername_WhenUserExists_WithAdminRole_ReturnsAdminUserDetails() {
        String username = "admin.user";
        UserRegistered adminUser = new UserRegistered(
            "Admin", "User", username, "admin123", 
            "admin@email.com", Role.ADMIN, Gender.MALE, 
            "Roma", "Via Admin 1", "06-1234567", "DMNUSR80A01H501X"
        );
        
        when(userRepository.findByUsername(username)).thenReturn(Optional.of(adminUser));
        
        UserDetails userDetails = userProfileService.loadUserByUsername(username);
        
        assertNotNull(userDetails);
        assertEquals(username, userDetails.getUsername());
        assertTrue(userDetails.getAuthorities().stream()
            .anyMatch(auth -> auth.getAuthority().equals("ADMIN")));
        
        verify(userRepository, times(1)).findByUsername(username);
    }

    @Test(expected = NoSuchElementException.class)
    public void testLoadUserByUsername_WhenUserNotFound_ThrowsException() {
        String username = "nonexistent.user";

        when(userRepository.findByUsername(username)).thenReturn(Optional.empty());

        try {
            userProfileService.loadUserByUsername(username);
        } catch (NoSuchElementException e) {
            verify(userRepository, times(1)).findByUsername(username);
            throw e;
        }
    }

    @Test
    public void testLoadUserByUsername_WhenUserNotFound_ThrowsExceptionWithCorrectMessage() {
        String username = "nonexistent.user";

        when(userRepository.findByUsername(username)).thenReturn(Optional.empty());

        try {
            userProfileService.loadUserByUsername(username);
            fail("Dovrebbe lanciare NoSuchElementException");
        } catch (NoSuchElementException e) {
            assertNotNull(e.getMessage());
            verify(userRepository, times(1)).findByUsername(username);
        }
    }
}
