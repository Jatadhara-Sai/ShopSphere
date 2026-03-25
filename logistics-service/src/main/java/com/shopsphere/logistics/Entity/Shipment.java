package com.shopsphere.logistics.Entity;

import java.time.LocalDateTime;

public class Shipment {
    private String shipmentId;
    private String orderId;
    private String carrier;
    private String trackingUrl;
    private String status;
    private LocalDateTime estimatedDelivery;

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    public String getTrackingUrl() {
        return trackingUrl;
    }

    public void setTrackingUrl(String trackingUrl) {
        this.trackingUrl = trackingUrl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public void setEstimatedDelivery(LocalDateTime estimatedDelivery) {
        this.estimatedDelivery = estimatedDelivery;
    }

    public Shipment(String shipmentId, String orderId, String carrier, String status) {
        this.shipmentId = shipmentId;
        this.orderId = orderId;
        this.carrier = carrier;
        this.status = status;
        this.trackingUrl = "https://track.it/" + shipmentId;
        this.estimatedDelivery = LocalDateTime.now().plusDays(5);
    }

}