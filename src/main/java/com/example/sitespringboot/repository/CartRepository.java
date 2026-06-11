package com.example.sitespringboot.repository;

import com.example.sitespringboot.model.Cart;
import com.example.sitespringboot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUser(User user);
} 