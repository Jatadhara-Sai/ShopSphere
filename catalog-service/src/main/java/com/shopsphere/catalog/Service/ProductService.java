package com.shopsphere.catalog.Service;

import com.shopsphere.catalog.Entity.CustomOption;
import com.shopsphere.catalog.Entity.Product;
import com.shopsphere.catalog.RequestDTO.CustomOptionRequestDTO;

import java.util.List;

public interface ProductService {
    Product createProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Long id);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);

    double calculatePrice(Long id);

    CustomOption createProductUserPreference(CustomOptionRequestDTO dto);

}