package it.univr.track.repository;

import it.univr.track.entity.UserRegistered;
import it.univr.track.entity.enumeration.Gender;
import it.univr.track.entity.enumeration.Role;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

import static org.junit.Assert.*;

/**
 * Test unitari per UserRepository.
 * Verifica le operazioni CRUD e le query custom.
 */
@RunWith(SpringRunner.class)
@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testSave_WithValidUser_SavesSuccessfully() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        
        UserRegistered saved = userRepository.save(user);
        
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("mario.rossi", saved.getUsername());
        assertEquals("Mario", saved.getFirstname());
    }

    @Test
    public void testFindById_WhenExists_ReturnsUser() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        UserRegistered saved = userRepository.save(user);
        
        Optional<UserRegistered> found = userRepository.findById(saved.getId());
        
        assertTrue(found.isPresent());
        assertEquals("mario.rossi", found.get().getUsername());
    }

    @Test
    public void testFindById_WhenNotExists_ReturnsEmpty() {
        Optional<UserRegistered> found = userRepository.findById(999L);
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindByUsername_WhenExists_ReturnsUser() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        userRepository.save(user);
        
        Optional<UserRegistered> found = userRepository.findByUsername("mario.rossi");
        
        assertTrue(found.isPresent());
        assertEquals("mario.rossi", found.get().getUsername());
        assertEquals("Mario", found.get().getFirstname());
    }

    @Test
    public void testFindByUsername_WhenNotExists_ReturnsEmpty() {
        Optional<UserRegistered> found = userRepository.findByUsername("nonexistent");
        
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindByUsername_IsCaseSensitive() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        userRepository.save(user);
        
        Optional<UserRegistered> found = userRepository.findByUsername("MARIO.ROSSI");
        
        // La ricerca è case-sensitive, quindi non dovrebbe trovare nulla
        assertFalse(found.isPresent());
    }

    @Test
    public void testSave_WithAdminRole_SavesSuccessfully() {
        UserRegistered admin = new UserRegistered(
            "Admin", "User", "admin.user", "admin123", 
            "admin@email.com", Role.ADMIN, Gender.MALE, 
            "Roma", "Via Admin 1", "06-1234567", "DMNUSR80A01H501X"
        );
        
        UserRegistered saved = userRepository.save(admin);
        
        assertNotNull(saved);
        assertEquals(Role.ADMIN, saved.getRole());
    }

    @Test
    public void testDelete_RemovesUser() {
        UserRegistered user = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        UserRegistered saved = userRepository.save(user);
        Long id = saved.getId();
        
        userRepository.delete(saved);
        
        Optional<UserRegistered> found = userRepository.findById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testFindAll_ReturnsAllUsers() {
        UserRegistered user1 = new UserRegistered(
            "Mario", "Rossi", "mario.rossi", "password123", 
            "mario@email.com", Role.USER, Gender.MALE, 
            "Milano", "Via Roma 1", "02-1234567", "RSSMRA80A01H501X"
        );
        UserRegistered user2 = new UserRegistered(
            "Luigi", "Verdi", "luigi.verdi", "password456", 
            "luigi@email.com", Role.USER, Gender.MALE, 
            "Roma", "Via Garibaldi 2", "06-7654321", "VRDLGI80A01H501X"
        );
        
        userRepository.save(user1);
        userRepository.save(user2);
        
        assertEquals(2, ((java.util.Collection<?>) userRepository.findAll()).size());
    }
}
