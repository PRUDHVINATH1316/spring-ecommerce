package com.prudhvi.spring_ecommerce.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "Orders")
public class Order {
    @Id
    @GeneratedValue(strategy  = GenerationType.IDENTITY)
    private Long Id;
    private String emial;
    private Long productId;
    private int quantity;
    private double price;

}
