package it.univr.track.repository;

import it.univr.track.entity.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
    List<Shipment> findByTrackingActive(Boolean trackingActive);
    
    @Query("SELECT s FROM Shipment s LEFT JOIN FETCH s.shipmentProducts sp LEFT JOIN FETCH sp.product WHERE s.id = :id")
    Optional<Shipment> findByIdWithProducts(@Param("id") Long id);
    
    @Query("SELECT DISTINCT s FROM Shipment s " +
           "WHERE (:startDate IS NULL OR s.scheduledDate >= :startDate) " +
           "AND (:endDate IS NULL OR s.scheduledDate <= :endDate) " +
           "AND (:trackingActive IS NULL OR s.trackingActive = :trackingActive) " +
           "AND (:deviceId IS NULL OR EXISTS (SELECT d FROM Device d WHERE d.shipment = s AND d.id = :deviceId)) " +
           "AND (:customerName IS NULL OR LOWER(s.customer.name) LIKE LOWER(CONCAT('%', :customerName, '%'))) " +
           "AND (:productSearch IS NULL OR EXISTS (SELECT sp FROM ShipmentProduct sp WHERE sp.shipment = s AND " +
           "(LOWER(sp.product.name) LIKE LOWER(CONCAT('%', :productSearch, '%')) OR LOWER(sp.product.code) LIKE LOWER(CONCAT('%', :productSearch, '%')))))")
    List<Shipment> findFilteredShipments(
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate,
        @Param("trackingActive") Boolean trackingActive,
        @Param("deviceId") Long deviceId,
        @Param("customerName") String customerName,
        @Param("productSearch") String productSearch
    );
}

