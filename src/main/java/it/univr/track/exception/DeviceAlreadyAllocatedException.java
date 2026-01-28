package it.univr.track.exception;

public class DeviceAlreadyAllocatedException extends RuntimeException {
    public DeviceAlreadyAllocatedException(String message) {
        super(message);
    }
    
    public DeviceAlreadyAllocatedException(Long deviceId, Long shipmentId) {
        super("Il device con id " + deviceId + " è già allocato alla spedizione con id: " + shipmentId);
    }
}
