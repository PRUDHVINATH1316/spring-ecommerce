package com.prudhvi.spring_ecommerce.DTO;

import lombok.Data;

@Data
public class OrderResponseDto {
    private Long id;
    private String userEmail;
    private Long productid;
    private Double totalprice;
    private int quantity;
}
