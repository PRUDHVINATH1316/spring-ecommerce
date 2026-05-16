package com.prudhvi.spring_ecommerce.Controller;

import com.prudhvi.spring_ecommerce.DTO.ProductRequestDto;
import com.prudhvi.spring_ecommerce.DTO.ProductResponseDto;
import com.prudhvi.spring_ecommerce.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productservice;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ProductResponseDto addProduct(@Valid  @RequestBody ProductRequestDto dto){
        return productservice.addproduct(dto);
    }

    @GetMapping("/all")
    public List<ProductResponseDto> getAllProducts() {
        return productservice.getAllProducts();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productservice.deleteProduct(id);
        return "Product deleted";
    }

}
