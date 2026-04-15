package com.example.inventory_management.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private Long id;

    private String itemName;

    private BigDecimal price;

    private Integer availableProducts;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
