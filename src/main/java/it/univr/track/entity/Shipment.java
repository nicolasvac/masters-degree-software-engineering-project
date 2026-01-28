package it.univr.track.entity;

import it.univr.track.entity.enumeration.ShipmentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Setter
@Getter
public class Shipment extends AbstractEntity {
    
    @Column(nullable = false)
    private String destinationAddress;
    
    @Column(nullable = false)
    private Boolean trackingActive = false;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Customer customer;
    
    @OneToMany(mappedBy = "shipment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ShipmentProduct> shipmentProducts = new ArrayList<>();
    
    @Column(nullable = false)
    private LocalDate scheduledDate;
    
    private LocalDate deliveryDate;
    
    private String notes;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ShipmentStatus status = ShipmentStatus.TO_DELIVER;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "shipment", cascade = {}, orphanRemoval = false)
    private List<Device> devices = new ArrayList<>();
    
    /**
     * Restituisce il device associato alla spedizione (massimo uno)
     * @return il device associato o null se non presente
     */
    public Device getDevice() {
        if (devices != null && !devices.isEmpty()) {
            return devices.get(0);
        }
        return null;
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public Shipment(String destinationAddress) {
        this.destinationAddress = destinationAddress;
        this.trackingActive = false;
        this.devices = new ArrayList<>();
        this.shipmentProducts = new ArrayList<>();
        this.status = ShipmentStatus.TO_DELIVER;
    }
    
    public Shipment(Customer customer, String destinationAddress, LocalDate scheduledDate, String notes) {
        this.customer = customer;
        this.destinationAddress = destinationAddress;
        this.scheduledDate = scheduledDate;
        this.notes = notes;
        this.trackingActive = false;
        this.devices = new ArrayList<>();
        this.shipmentProducts = new ArrayList<>();
        this.status = ShipmentStatus.TO_DELIVER;
    }
}
