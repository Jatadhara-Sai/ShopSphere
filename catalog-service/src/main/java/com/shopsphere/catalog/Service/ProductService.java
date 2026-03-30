package com.shopsphere.catalog.Service;


import com.shopsphere.catalog.Entity.CustomOption;
import com.shopsphere.catalog.Entity.Product;
import com.shopsphere.catalog.Exception.ResourceNotFoundException;
import com.shopsphere.catalog.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product createProduct(Product product)
    {
      for(CustomOption option: product.getCustomOptions()){
          option.setProduct(product);
      }
      return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id "+id));
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product updateProduct(Long id,Product updatedproduct)
    {
        Product update=getProductById(id);

        update.setName(updatedproduct.getName());
        update.setBasePrice(updatedproduct.getBasePrice());
        update.setPreviewImage(updatedproduct.getPreviewImage());

        for(CustomOption option: updatedproduct.getCustomOptions())
        {
            option.setProduct(update);
            update.getCustomOptions().add(option);

        }
        return productRepository.save(update);
    }

    public void deleteProduct(Long id)
    {
        Product product = getProductById(id);
        productRepository.delete(product);
    }



    public double calculatePrice(Long id) {
        Product product=getProductById(id);
        double price = product.getBasePrice();

        for(CustomOption option:product.getCustomOptions()){
            price+=option.getPriceAdjustment();
        }
        return price;
    }
}
