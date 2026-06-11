package com.example.sitespringboot.service;

import com.example.sitespringboot.model.Cart;
import com.example.sitespringboot.model.CartItem;
import com.example.sitespringboot.model.Product;
import com.example.sitespringboot.model.User;
import com.example.sitespringboot.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductService productService;

    @Transactional
    public Cart getOrCreateCart(User user) {
        Cart cart = cartRepository.findByUser(user);
        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            cart = cartRepository.save(cart);
        }
        cart.calculateTotal();
        return cart;
    }

    @Transactional
    public void addToCart(User user, Long productId, int quantity) {
        if (productId == null) {
            throw new IllegalArgumentException("Ürün ID'si boş olamaz");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Miktar 0'dan büyük olmalıdır");
        }

        Cart cart = getOrCreateCart(user);
        Product product = productService.getProductById(productId);

        if (product == null) {
            throw new IllegalArgumentException("Ürün bulunamadı");
        }

        CartItem existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cart.getItems().add(newItem);
        }
        cart.calculateTotal();
        cartRepository.save(cart);
    }

    @Transactional
    public void removeFromCart(User user, Long productId) {
        if (productId == null) {
            throw new IllegalArgumentException("Ürün ID'si boş olamaz");
        }

        Cart cart = getOrCreateCart(user);
        cart.getItems().removeIf(item -> item.getProduct().getId().equals(productId));
        cart.calculateTotal();
        cartRepository.save(cart);
    }

    @Transactional
    public void updateQuantity(User user, Long productId, int quantity) {
        if (productId == null) {
            throw new IllegalArgumentException("Ürün ID'si boş olamaz");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Miktar 0'dan büyük olmalıdır");
        }

        Cart cart = getOrCreateCart(user);
        cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .ifPresent(item -> {
                    item.setQuantity(quantity);
                    cart.calculateTotal();
                    cartRepository.save(cart);
                });
    }

    @Transactional
    public void clearCart(User user) {
        Cart cart = getOrCreateCart(user);
        cart.getItems().clear();
        cart.calculateTotal();
        cartRepository.save(cart);
    }
} 