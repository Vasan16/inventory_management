package com.example.inventory_management.mapper;

import com.example.inventory_management.Dto.ProductDTO;
import com.example.inventory_management.Entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    Product mapProductDTOToProduct(ProductDTO productDTO);
    ProductDTO mapProductToProductDTO(Product product);
}
