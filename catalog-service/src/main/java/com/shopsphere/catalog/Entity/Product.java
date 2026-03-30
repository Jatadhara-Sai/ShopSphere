package com.shopsphere.catalog.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "product")
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String name;

    @JsonManagedReference
    @OneToMany(mappedBy = "product", cascade= CascadeType.ALL, orphanRemoval=true)
    private List<CustomOption> customOptions =new ArrayList<>();

    private Double basePrice;

    private String previewImage;

    public String getPreviewImage() {
        return previewImage;
    }

    public void setPreviewImage(String previewImage) {
        this.previewImage = previewImage;
    }

    public Double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Double basePrice) {
        this.basePrice = basePrice;
    }

    public List<CustomOption> getCustomOptions() {
        return customOptions;
    }

    public void setCustomOptions(List<CustomOption> customOptions) {
        this.customOptions = customOptions;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getProductId() {
        return productId;
    }

    public void setProductId(long productId) {
        this.productId = productId;
    }

    public Product(){}

    public Product(long productId, String name, List<CustomOption> customOptions, Double basePrice, String previewImage) {
        this.productId = productId;
        this.name = name;
        this.customOptions = customOptions;
        this.basePrice = basePrice;
        this.previewImage = previewImage;
    }
}

