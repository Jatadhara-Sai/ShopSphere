package com.shopsphere.catalog.Mapper;

import com.shopsphere.catalog.Entity.CustomOption;
import com.shopsphere.catalog.Entity.Product;
import com.shopsphere.catalog.RequestDTO.ProductRequestDTO;
import com.shopsphere.catalog.RequestDTO.CustomOptionRequestDTO;
import com.shopsphere.catalog.ResponseDTO.CustomOptionResponseDTO;
import com.shopsphere.catalog.ResponseDTO.ProductResponseDTO;
import java.util.List;

public class ProductMapper {
    public static Product toEntity(ProductRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setBasePrice(dto.getBasePrice());
        product.setPreviewImage(dto.getPreviewImage());

        if (dto.getCustomOptions() != null) {
            List<CustomOption> options = dto.getCustomOptions().stream().map(o -> {
                CustomOption option = new CustomOption();
                option.setType(o.getType());
                option.setValue(o.getValue());
                option.setPriceAdjustment(o.getPriceAdjustment());
                option.setProduct(product);
                return option;

            }).toList();

            product.setCustomOptions(options);
        }
        return product;

    }

    public static ProductResponseDTO toDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setProductId(product.getProductId());
        dto.setName(product.getName());
        dto.setBasePrice(product.getBasePrice());
        dto.setPreviewImage(product.getPreviewImage());

        List<CustomOptionResponseDTO> options =
                product.getCustomOptions().stream().map(o -> {
                CustomOptionResponseDTO res = new CustomOptionResponseDTO();
                res.setId(o.getId());
                res.setType(o.getType());
                res.setValue(o.getValue());
                res.setPriceAdjustment(o.getPriceAdjustment());
                return res;

                }).toList();

        dto.setCustomOptions(options);
        return dto;

    }

    public static CustomOption toEntity(CustomOptionRequestDTO dto, Product product) {

        CustomOption option = new CustomOption();
        option.setType(dto.getType());
        option.setValue(dto.getValue());
        option.setPriceAdjustment(dto.getPriceAdjustment());
        option.setProduct(product);

        return option;

    }

    public static CustomOptionResponseDTO toDTO(CustomOption option) {

        CustomOptionResponseDTO dto = new CustomOptionResponseDTO();
        dto.setId(option.getId());
        dto.setType(option.getType());
        dto.setValue(option.getValue());
        dto.setPriceAdjustment(option.getPriceAdjustment());

        return dto;

    }

}