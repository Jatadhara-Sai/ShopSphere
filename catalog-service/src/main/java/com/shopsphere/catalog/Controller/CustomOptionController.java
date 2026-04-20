package com.shopsphere.catalog.Controller;

import com.shopsphere.catalog.Entity.CustomOption;
import com.shopsphere.catalog.Service.CustomOptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/options")
public class CustomOptionController {
    
    @Autowired
    private CustomOptionService optionService;

    // Added Role Check to Create
    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody CustomOption option,
            @RequestHeader(value = "X-User-Role", defaultValue = "UNKNOWN") String role) {
        
        if (!"ROLE_ADMIN".equals(role) && !"ROLE_SELLER".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access Denied: Only Admins and Sellers can create options.");
        }
        
        return ResponseEntity.ok(optionService.saveOption(option));
    }

    // Get All can usually remain public or unrestricted
    @GetMapping
    public ResponseEntity<List<CustomOption>> getAll() {
        return ResponseEntity.ok(optionService.getAllOptions());
    }

    // Added Role Check to Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Role", defaultValue = "UNKNOWN") String role) {
            
        if (!"ROLE_ADMIN".equals(role) && !"ROLE_SELLER".equals(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access Denied: Only Admins and Sellers can delete options.");
        }

        optionService.deleteOption(id);
        return ResponseEntity.ok("Option deleted successfully");
    }
}