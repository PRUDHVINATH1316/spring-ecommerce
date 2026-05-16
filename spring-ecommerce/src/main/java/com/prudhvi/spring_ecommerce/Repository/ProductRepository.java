package com.prudhvi.spring_ecommerce.Repository;

import com.prudhvi.spring_ecommerce.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long>{

}
