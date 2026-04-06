package com.shopsphere.catalog.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="custom_option")
@Data
@NoArgsConstructor
@AllArgsConstructor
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


}