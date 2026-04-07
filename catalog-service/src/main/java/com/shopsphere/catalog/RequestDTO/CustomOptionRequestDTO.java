package com.shopsphere.catalog.RequestDTO;

import lombok.Data;

@Data
public class CustomOptionRequestDTO {
    private String type;
    private String value;
    private Double priceAdjustment;
    private Long productId;
}
