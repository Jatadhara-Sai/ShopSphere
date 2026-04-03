package com.shopsphere.catalog.Controller;

import com.shopsphere.catalog.Entity.CustomOption;
import com.shopsphere.catalog.Mapper.ProductMapper;
import com.shopsphere.catalog.RequestDTO.CustomOptionRequestDTO;
import com.shopsphere.catalog.RequestDTO.ProductRequestDTO;
import com.shopsphere.catalog.ResponseDTO.CustomOptionResponseDTO;
import com.shopsphere.catalog.ResponseDTO.ProductResponseDTO;
import com.shopsphere.catalog.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    @Autowired
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDTO> create( @RequestBody ProductRequestDTO dto) {
        ProductResponseDTO response = ProductMapper.toDTO(
                productService.createProduct(ProductMapper.toEntity(dto))
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAll() {
        List<ProductResponseDTO> products = productService.getAllProducts()
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getById(@PathVariable Long id) {
        // Assuming service throws an exception if not found, caught by Global Exception Handler
        return ResponseEntity.ok(ProductMapper.toDTO(productService.getProductById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> update(@PathVariable Long id,  @RequestBody ProductRequestDTO dto) {
        return ResponseEntity.ok(
                ProductMapper.toDTO(productService.updateProduct(id, ProductMapper.toEntity(dto)))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build(); // 204 No Content is standard for deletes
    }

    @GetMapping("/{id}/price")
    public ResponseEntity<Double> getPrice(@PathVariable Long id) {
        return ResponseEntity.ok(productService.calculatePrice(id));
    }

    @PostMapping("/custom")
    public ResponseEntity<CustomOptionResponseDTO> createCustom(@RequestBody CustomOptionRequestDTO dto) {
        CustomOption option = productService.createProductUserPreference(dto);
        return new ResponseEntity<>(ProductMapper.toDTO(option), HttpStatus.CREATED);
    }
}