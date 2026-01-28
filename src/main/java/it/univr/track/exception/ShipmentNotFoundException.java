package it.univr.track.exception;

public class ShipmentNotFoundException extends RuntimeException {
    public ShipmentNotFoundException(String message) {
        super(message);
    }
    
    public ShipmentNotFoundException(Long id) {
        super("Spedizione non trovata con id: " + id);
    }
}
