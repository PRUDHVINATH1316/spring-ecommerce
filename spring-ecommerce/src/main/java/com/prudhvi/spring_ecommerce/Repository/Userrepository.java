package com.prudhvi.spring_ecommerce.Repository;

import com.prudhvi.spring_ecommerce.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Userrepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}