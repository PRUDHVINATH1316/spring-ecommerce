package com.prudhvi.spring_ecommerce.Service;

import com.prudhvi.spring_ecommerce.DTO.ProductRequestDto;
import com.prudhvi.spring_ecommerce.DTO.ProductResponseDto;
import com.prudhvi.spring_ecommerce.Entity.Product;
import com.prudhvi.spring_ecommerce.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public ProductResponseDto addproduct(ProductRequestDto dto){

        Product product = new Product();

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        Product saved = productRepository.save(product);

        ProductResponseDto responseDto = new ProductResponseDto();

        responseDto.setId(saved.getId());
        responseDto.setName(saved.getName());
        responseDto.setPrice(saved.getPrice());
        responseDto.setQuantity(saved.getQuantity());

        return responseDto;
    }

    public List<ProductResponseDto> getAllProducts() {

        List<Product> products = productRepository.findAll();

        return products.stream().map(product -> {
            ProductResponseDto dto = new ProductResponseDto();
            dto.setId(product.getId());
            dto.setName(product.getName());
            dto.setPrice(product.getPrice());
            dto.setQuantity(product.getQuantity());
            return dto;
        }).toList();
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
