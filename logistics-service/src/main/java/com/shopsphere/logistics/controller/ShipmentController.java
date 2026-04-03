package com.shopsphere.logistics.controller;


import com.shopsphere.logistics.entity.Shipment;
import com.shopsphere.logistics.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @GetMapping("")
    public List<Shipment> getAllShipments()
    {
        return shipmentService.getAllShipments();
    }

    @PostMapping("/createShipment/{orderId}")
    public Shipment createShipment(@PathVariable String orderId) {
        return shipmentService.createShipment(orderId);
    }


    @GetMapping("/order/{orderId}")
    public Shipment getByOrderId(@PathVariable String orderId) {
        return shipmentService.getShipmentByOrderId(orderId);
    }

}
