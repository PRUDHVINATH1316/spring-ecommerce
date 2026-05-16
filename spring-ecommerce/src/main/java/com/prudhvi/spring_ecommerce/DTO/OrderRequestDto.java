package com.prudhvi.spring_ecommerce.DTO;

import lombok.Data;

@Data
public class OrderRequestDto {
    private Long ProductId;
    private int Quantity;
}
