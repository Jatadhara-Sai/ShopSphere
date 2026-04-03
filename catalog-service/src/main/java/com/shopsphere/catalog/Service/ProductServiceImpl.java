package com.shopsphere.catalog.Service;

import com.shopsphere.catalog.Entity.CustomOption;
import com.shopsphere.catalog.Entity.Product;
import com.shopsphere.catalog.Exception.ResourceNotFoundException;
import com.shopsphere.catalog.Mapper.ProductMapper;
import com.shopsphere.catalog.Repository.ProductRepository;
import com.shopsphere.catalog.RequestDTO.CustomOptionRequestDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Transactional // Ensures rollback if save fails
    public Product createProduct(Product product) {
        if (product.getCustomOptions() != null) {
            product.getCustomOptions().forEach(o -> o.setProduct(product));
        }
        log.info("Creating product {}", product.getName());
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    @Transactional
    public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = getProductById(id);

        existing.setName(updatedProduct.getName());
        existing.setBasePrice(updatedProduct.getBasePrice());
        existing.setPreviewImage(updatedProduct.getPreviewImage());

        // This requires orphanRemoval = true in the Entity
        existing.getCustomOptions().clear();

        if (updatedProduct.getCustomOptions() != null) {
            updatedProduct.getCustomOptions().forEach(o -> {
                o.setProduct(existing);
                existing.getCustomOptions().add(o);
            });
        }

        return productRepository.save(existing);
    }

    @Transactional
    public void deleteProduct(Long id) {
        // You can also use productRepository.deleteById(id)
        // but fetching first ensures the ResourceNotFoundException is thrown
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    public double calculatePrice(Long id) {
        Product product = getProductById(id);
        return product.getBasePrice() +
                product.getCustomOptions().stream()
                        .mapToDouble(CustomOption::getPriceAdjustment)
                        .sum();
    }

    @Transactional
    public CustomOption createProductUserPreference(CustomOptionRequestDTO dto) {
        Product product = getProductById(dto.getProductId());
        CustomOption option = ProductMapper.toEntity(dto, product);

        // Let Hibernate manage the state via the managed 'product' entity
        product.getCustomOptions().add(option);
        return option;
        // With @Transactional, you don't even need to call save() here
        // if the entity is already managed, but calling it doesn't hurt.
    }
}
