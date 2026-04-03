package com.shopsphere.catalog.ResponseDTO;

import lombok.Data;
import java.util.List;

@Data
public class ProductResponseDTO {
    private Long productId;
    private String name;
    private Double basePrice;
    private String previewImage;
    private List<CustomOptionResponseDTO> customOptions;
}
