package com.app.ecom.dto;

import lombok.Data;

@Data
public class CartRequestDto {
    private Long productId;
    private Integer quantity;
}
