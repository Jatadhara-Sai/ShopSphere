package com.shopsphere.logistics.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/shipments")
public class ShipmentController {

    @GetMapping("/{id}")
    public String getTrackingInfo(@PathVariable String id) {
        return "Shipment ID: " + id + " | Status: IN_TRANSIT | Carrier: Delhivery | ETA: 2 Days";
    }

    @PostMapping
    public String postTrackingInfo(@RequestParam String orderId) {
        return "SUCCESS: Shipment initialized for Order " + orderId;
    }

    @PatchMapping("/{id}")
    public String patchTrackingInfo(@PathVariable String id, @RequestParam String status) {
        return "UPDATED: Shipment " + id + " is now " + status;
    }
}