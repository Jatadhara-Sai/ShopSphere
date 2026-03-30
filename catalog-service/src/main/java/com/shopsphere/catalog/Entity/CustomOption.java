package com.shopsphere.catalog.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name="custom_option")
public class CustomOption{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String value;
    private double priceAdjustment;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name= "product_id")
    private Product product;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public double getPriceAdjustment() {
        return priceAdjustment;
    }

    public void setPriceAdjustment(double priceAdjustment) {
        this.priceAdjustment = priceAdjustment;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
    public CustomOption()
    {

    }
    public CustomOption(Long id, String type, String color, double priceAdjustment, Product product) {
        this.id = id;
        this.type = type;
        this.value = value;
        this.priceAdjustment = priceAdjustment;
        this.product = product;
    }
}