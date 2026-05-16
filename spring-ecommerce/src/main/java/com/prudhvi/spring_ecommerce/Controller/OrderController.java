package com.prudhvi.spring_ecommerce.Controller;

import com.prudhvi.spring_ecommerce.DTO.OrderRequestDto;
import com.prudhvi.spring_ecommerce.DTO.OrderResponseDto;
import com.prudhvi.spring_ecommerce.Service.OrderService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public OrderResponseDto placeOrder(@RequestBody OrderRequestDto dto) {
        String userEmail = (String) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
        return orderService.placeOrder(dto, userEmail);

    }


}
