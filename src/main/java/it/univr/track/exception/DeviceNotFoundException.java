package it.univr.track.exception;

public class DeviceNotFoundException extends RuntimeException {
    public DeviceNotFoundException(String message) {
        super(message);
    }
    
    public DeviceNotFoundException(Long id) {
        super("Device non trovato con id: " + id);
    }
}
