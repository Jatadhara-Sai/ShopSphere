package com.shopsphere.catalog.ResponseDTO;


import lombok.Data;

@Data
public class CustomOptionResponseDTO {
    private Long id;
    private String type;
    private String value;
    private Double priceAdjustment;
}
