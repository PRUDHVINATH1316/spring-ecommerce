package com.prudhvi.spring_ecommerce.DTO;
import jakarta.validation.constraints.*;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequestDto {
    @NotNull(message = "name is Required")
    private String name;
    @Positive(message ="price must be Positive")
    private double price;
    @Min(value = 0,message = "Quantity cannot be negative")
    private int quantity;
}
