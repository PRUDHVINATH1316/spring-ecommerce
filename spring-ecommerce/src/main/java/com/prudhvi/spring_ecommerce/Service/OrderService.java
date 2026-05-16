package com.prudhvi.spring_ecommerce.Service;

import com.prudhvi.spring_ecommerce.DTO.OrderRequestDto;
import com.prudhvi.spring_ecommerce.DTO.OrderResponseDto;
import com.prudhvi.spring_ecommerce.Entity.Order;
import com.prudhvi.spring_ecommerce.Entity.Product;
import com.prudhvi.spring_ecommerce.Repository.OrderRepository;
import com.prudhvi.spring_ecommerce.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    public OrderResponseDto placeOrder(OrderRequestDto dto,String useremail){

        Product product = productRepository.findById(dto.getProductId()).orElseThrow(() -> new RuntimeException("product not found"));

        if(product.getQuantity() < dto.getQuantity()){
            throw new RuntimeException("Not Enough Stock");
        }

        product.setQuantity(product.getQuantity()-dto.getQuantity());
        productRepository.save(product);

        Order order = new Order();
        order.setEmial(useremail);
        order.setProductId(product.getId());
        order.setQuantity(dto.getQuantity());
        order.setPrice(product.getPrice() * dto.getQuantity());

        Order saved = orderRepository.save(order);

        OrderResponseDto res = new OrderResponseDto();
        res.setId(saved.getId());
        res.setUserEmail(useremail);
        res.setProductid(product.getId());
        res.setQuantity(dto.getQuantity());
        res.setTotalprice(saved.getPrice());
        return res;
    }
}
