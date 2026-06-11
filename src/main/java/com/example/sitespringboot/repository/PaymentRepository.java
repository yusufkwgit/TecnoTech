package com.example.sitespringboot.repository;

import com.example.sitespringboot.model.Payment;
import com.example.sitespringboot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUser(User user);
    Payment findByTransactionId(String transactionId);
} 