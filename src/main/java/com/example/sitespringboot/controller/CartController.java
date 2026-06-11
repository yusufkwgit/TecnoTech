package com.example.sitespringboot.controller;

import com.example.sitespringboot.model.Cart;
import com.example.sitespringboot.model.User;
import com.example.sitespringboot.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String viewCart(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        Cart cart = cartService.getOrCreateCart(user);
        model.addAttribute("cart", cart);
        return "cart";
    }

    @PostMapping("/add")
    @ResponseBody
    public String addToCart(@RequestParam Long productId, 
                          @RequestParam(defaultValue = "1") int quantity,
                          HttpSession session) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                return "error: Lütfen önce giriş yapın";
            }
            if (productId == null) {
                return "error: Ürün ID'si boş olamaz";
            }
            cartService.addToCart(user, productId, quantity);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/remove")
    @ResponseBody
    public String removeFromCart(@RequestParam Long productId, HttpSession session) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                return "error: Lütfen önce giriş yapın";
            }
            if (productId == null) {
                return "error: Ürün ID'si boş olamaz";
            }
            cartService.removeFromCart(user, productId);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "error: " + e.getMessage();
        }
    }

    @PostMapping("/update")
    @ResponseBody
    public String updateQuantity(@RequestParam Long productId, 
                               @RequestParam int quantity,
                               HttpSession session) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                return "error: Lütfen önce giriş yapın";
            }
            if (productId == null) {
                return "error: Ürün ID'si boş olamaz";
            }
            if (quantity <= 0) {
                return "error: Miktar 0'dan büyük olmalıdır";
            }
            cartService.updateQuantity(user, productId, quantity);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "error: " + e.getMessage();
        }
    }

    @GetMapping("/count")
    @ResponseBody
    public String getCartCount(HttpSession session) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                return "0";
            }
            Cart cart = cartService.getOrCreateCart(user);
            return String.valueOf(cart.getItems().size());
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }
} 