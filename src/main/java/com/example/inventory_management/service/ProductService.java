package com.example.inventory_management.service;

import com.example.inventory_management.Dto.ProductDTO;
import com.example.inventory_management.Entity.Product;
import com.example.inventory_management.mapper.ProductMapper;
import com.example.inventory_management.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public List<ProductDTO> listAllProducts() {
        List<Product> products = productRepo.findAll();

        List<ProductDTO> productDTOList =
                products.stream().map(product -> ProductMapper.INSTANCE.mapProductToProductDTO(product)).collect(Collectors.toList());

        return productDTOList;

    }
}
