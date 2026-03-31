package com.shopsphere.inventory.controller;

import com.shopsphere.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
    
@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/check/{productId}")
    public ResponseEntity<Boolean> checkStock(
            @PathVariable("productId") String productId,
            @RequestParam("qty") Integer qty) {

        boolean inStock = inventoryService.checkStock(productId, qty);
        return ResponseEntity.ok(inStock);
    }

    @PostMapping("/deduct/{productId}")
    public ResponseEntity<String> deductStock(
            @PathVariable("productId") String productId,
            @RequestParam("qty") Integer qty) {

        try {
            inventoryService.deductStock(productId, qty);
            return ResponseEntity.ok("Successfully deducted " + qty + " items for product: " + productId);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to deduct stock: " + e.getMessage());
        }
    }
}