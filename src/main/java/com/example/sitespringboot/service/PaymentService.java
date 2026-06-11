package com.example.sitespringboot.service;

import com.example.sitespringboot.model.Payment;
import com.example.sitespringboot.model.User;
import com.example.sitespringboot.model.Cart;
import com.example.sitespringboot.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Transactional
    public Payment processPayment(User user, Cart cart, String cardNumber, String cardHolderName, 
                                String expiryDate, String cvv) {
        Payment payment = new Payment();
        payment.setUser(user);
        payment.setCart(cart);
        payment.setCardNumber(maskCardNumber(cardNumber));
        payment.setCardHolderName(cardHolderName);
        payment.setExpiryDate(expiryDate);
        payment.setCvv("***");
        payment.setAmount(cart.getTotalAmount());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setTransactionId(generateTransactionId());
        
        // Burada gerçek bir ödeme işlemi entegrasyonu yapılabilir
        // Şimdilik başarılı kabul ediyoruz
        payment.setStatus("SUCCESS");
        
        return paymentRepository.save(payment);
    }

    public List<Payment> getUserPayments(User user) {
        return paymentRepository.findByUser(user);
    }

    public Payment getPaymentByTransactionId(String transactionId) {
        return paymentRepository.findByTransactionId(transactionId);
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }

    private String generateTransactionId() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
} 