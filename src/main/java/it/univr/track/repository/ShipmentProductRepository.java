package it.univr.track.repository;

import it.univr.track.entity.ShipmentProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShipmentProductRepository extends JpaRepository<ShipmentProduct, Long> {
    List<ShipmentProduct> findByShipmentId(Long shipmentId);
}
