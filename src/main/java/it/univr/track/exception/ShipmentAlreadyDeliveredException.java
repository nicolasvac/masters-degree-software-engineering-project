package it.univr.track.exception;

public class ShipmentAlreadyDeliveredException extends RuntimeException {
    public ShipmentAlreadyDeliveredException(String message) {
        super(message);
    }
    
    public ShipmentAlreadyDeliveredException(Long shipmentId) {
        super("La spedizione con id " + shipmentId + " è già stata consegnata");
    }
}
