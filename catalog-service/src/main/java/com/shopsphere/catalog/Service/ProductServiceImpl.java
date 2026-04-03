package com.shopsphere.catalog.Service;

import com.shopsphere.catalog.Entity.CustomOption;
import com.shopsphere.catalog.Entity.Product;
import com.shopsphere.catalog.Exception.ResourceNotFoundException;
import com.shopsphere.catalog.Mapper.ProductMapper;
import com.shopsphere.catalog.Repository.ProductRepository;
import com.shopsphere.catalog.RequestDTO.CustomOptionRequestDTO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    // Correct Manual Logger Declaration using SLF4J
    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final ProductRepository productRepository;

    @Override
    @Transactional
    public Product createProduct(Product product) {
        if (product.getCustomOptions() != null) {
            // Set the parent reference for each child (Bi-directional mapping)
            product.getCustomOptions().forEach(o -> o.setProduct(product));
        }
        log.info("Creating product with name: {}", product.getName());
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        log.info("Fetching all products from database");
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    @Override
    @Transactional
    public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = getProductById(id);

        existing.setName(updatedProduct.getName());
        existing.setBasePrice(updatedProduct.getBasePrice());
        existing.setPreviewImage(updatedProduct.getPreviewImage());

        // Clear existing options to replace them with the new set
        existing.getCustomOptions().clear();

        if (updatedProduct.getCustomOptions() != null) {
            updatedProduct.getCustomOptions().forEach(o -> {
                o.setProduct(existing);
                existing.getCustomOptions().add(o);
            });
        }

        log.info("Updating product ID: {}", id);
        return productRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        log.warn("Deleting product ID: {}", id);
        productRepository.delete(product);
    }

    @Override
    public double calculatePrice(Long id) {
        Product product = getProductById(id);
        return product.getBasePrice() +
                product.getCustomOptions().stream()
                        .mapToDouble(CustomOption::getPriceAdjustment)
                        .sum();
    }

    @Override
    @Transactional
    public CustomOption createProductUserPreference(CustomOptionRequestDTO dto) {
        Product product = getProductById(dto.getProductId());
        CustomOption option = ProductMapper.toEntity(dto, product);

        // Link option to product
        product.getCustomOptions().add(option);

        log.info("Added new preference option to product ID: {}", dto.getProductId());
        return option;
    }
}