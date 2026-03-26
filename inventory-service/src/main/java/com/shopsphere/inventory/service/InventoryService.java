package com.shopsphere.inventory.service;

import com.shopsphere.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @Transactional(readOnly = true)
    public boolean checkStock(String productId, Integer quantity) {
        return inventoryRepository.findById(productId)
                .map(item -> item.getStockLevel() >= quantity)
                .orElse(false);
    }

    @Transactional
    public void deductStock(String productId, Integer quantity) {
        inventoryRepository.findById(productId).ifPresent(item -> {
            if (item.getStockLevel() >= quantity) {
                item.setStockLevel(item.getStockLevel() - quantity);
                inventoryRepository.save(item);
            }
        });
    }
}