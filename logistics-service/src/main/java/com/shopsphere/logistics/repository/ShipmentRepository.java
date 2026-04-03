package com.shopsphere.logistics.repository;

import com.shopsphere.logistics.entity.Shipment;
import org.apache.el.stream.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ShipmentRepository extends JpaRepository<Shipment, String> {
    Shipment findByOrderId(String orderId);

}