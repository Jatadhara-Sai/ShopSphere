package com.shopsphere.catalog.RequestDTO;

import lombok.Data;

import java.util.List;

@Data
public class ProductRequestDTO {
    private String name;
    private Double basePrice;
    private String previewImage;
    private List<CustomOptionRequestDTO> customOptions;
}
