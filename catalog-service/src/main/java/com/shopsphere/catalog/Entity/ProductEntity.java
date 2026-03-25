package com.shopsphere.catalog.Entity;

import jakarta.persistence.*;
import java.util.Map;

@Entity
@Table(name = "product")
public class ProductEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long productId;

    private String name;

    @ElementCollection
    @CollectionTable(name = "product_custom_options", joinColumns = @JoinColumn(name = "product_id"))
    @MapKeyColumn(name = "option_key") // e.g., "color"
    @Column(name = "option_value")    // e.g., "Midnight Blue"
    private Map<String, String> customOptions;

    private Double basePrice;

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

    public Map<String, String> getCustomOptions() {
        return customOptions;
    }

    public void setCustomOptions(Map<String, String> customOptions) {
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

    private String previewImage;

    public ProductEntity(){}

    public ProductEntity(long productId, String name, Map<String, String> customOptions, Double basePrice, String previewImage) {
        this.productId = productId;
        this.name = name;
        this.customOptions = customOptions;
        this.basePrice = basePrice;
        this.previewImage = previewImage;
    }
}

