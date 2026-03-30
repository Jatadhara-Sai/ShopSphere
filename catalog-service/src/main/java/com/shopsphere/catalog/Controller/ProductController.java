package com.shopsphere.catalog.Controller;

import com.shopsphere.catalog.Entity.Product;
import com.shopsphere.catalog.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Product create(@RequestBody Product product)
    {
        return productService.createProduct(product);
    }

    @GetMapping
    public List<Product> getAll()
    {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id)
    {
        return productService.getProductById(id);
    }

    @GetMapping("/{id}/price")
    public double getPrice(@PathVariable Long id)
    {
        return productService.calculatePrice(id);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,@RequestBody Product product)
    {
        return productService.updateProduct(id,product);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id)
    {
        productService.deleteProduct(id);
        return "Product deleted Successfully";
    }

}
