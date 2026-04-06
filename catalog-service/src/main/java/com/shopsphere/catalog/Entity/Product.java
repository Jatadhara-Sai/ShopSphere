package com.shopsphere.catalog.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "product")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String name;
    private Double basePrice;
    private String previewImage;

    @JsonManagedReference
    @OneToMany(mappedBy = "product", cascade= CascadeType.ALL, orphanRemoval=true)
    private List<CustomOption> customOptions =new ArrayList<>();
}

