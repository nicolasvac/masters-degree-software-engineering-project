package it.univr.track.exception;

import it.univr.track.entity.enumeration.DeviceStatus;

public class DeviceNotAvailableException extends RuntimeException {
    public DeviceNotAvailableException(String message) {
        super(message);
    }
    
    public DeviceNotAvailableException(Long deviceId, DeviceStatus status) {
        super("Il device con id " + deviceId + " non è disponibile (stato: " + status + ")");
    }
}
