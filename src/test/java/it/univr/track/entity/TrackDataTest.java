package it.univr.track.entity;

import it.univr.track.entity.enumeration.Gender;
import it.univr.track.entity.enumeration.Role;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test unitari per TrackData entity.
 * Verifica che estenda correttamente UserRegistered.
 */
public class TrackDataTest {

    @Test
    public void testNoArgsConstructor_CreatesEmptyTrackData() {
        TrackData trackData = new TrackData();
        
        assertNotNull(trackData);
        assertNull(trackData.getId());
        assertTrue(trackData instanceof UserRegistered);
    }

    @Test
    public void testExtendsUserRegistered() {
        TrackData trackData = new TrackData();
        
        assertTrue(trackData instanceof UserRegistered);
        assertTrue(trackData instanceof AbstractEntity);
    }

    @Test
    public void testInheritsUserRegisteredFields() {
        TrackData trackData = new TrackData();
        
        trackData.setFirstname("Mario");
        trackData.setLastname("Rossi");
        trackData.setUsername("mario.rossi");
        trackData.setPassword("password123");
        trackData.setRole(Role.USER);
        trackData.setGender(Gender.MALE);
        
        assertEquals("Mario", trackData.getFirstname());
        assertEquals("Rossi", trackData.getLastname());
        assertEquals("mario.rossi", trackData.getUsername());
        assertEquals("password123", trackData.getPassword());
        assertEquals(Role.USER, trackData.getRole());
        assertEquals(Gender.MALE, trackData.getGender());
    }
}
