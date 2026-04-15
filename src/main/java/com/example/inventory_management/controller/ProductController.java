package com.example.inventory_management.controller;

import com.example.inventory_management.Dto.BuyProductDTO;
import com.example.inventory_management.Dto.ProductDTO;
import com.example.inventory_management.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {this.productService = productService;}

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getProducts(){
        List<ProductDTO> allProducts = productService.listAllProducts();
        return new ResponseEntity<>(allProducts, HttpStatus.OK);
    }

}
