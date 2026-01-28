package it.univr.track.exception;

public class DeviceNotAllocatedToShipmentException extends RuntimeException {
    public DeviceNotAllocatedToShipmentException(String message) {
        super(message);
    }
    
    public DeviceNotAllocatedToShipmentException(Long deviceId, Long shipmentId) {
        super("Il device con id " + deviceId + " non è allocato alla spedizione con id: " + shipmentId);
    }
}
