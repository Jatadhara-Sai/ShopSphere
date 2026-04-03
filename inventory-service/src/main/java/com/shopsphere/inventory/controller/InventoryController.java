package com.shopsphere.inventory.controller;

import com.shopsphere.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@Slf4j
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/check/{productId}")
    public ResponseEntity<Boolean> checkStock(
            @PathVariable("productId") String productId,
            @RequestParam("qty") Integer qty) {
        log.info("Received GET request to check stock for Product: {}", productId);
        boolean inStock = inventoryService.checkStock(productId, qty);
        return ResponseEntity.ok(inStock);
    }

    @PostMapping("/deduct/{productId}")
    public ResponseEntity<String> deductStock(
            @PathVariable("productId") String productId,
            @RequestParam("qty") Integer qty) {
        log.info("Received POST request to deduct stock for Product: {}", productId);
        inventoryService.deductStock(productId, qty);
        return ResponseEntity.ok("Successfully deducted " + qty + " items for product: " + productId);
    }
}