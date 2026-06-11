package com.example.sitespringboot.controller;

import com.example.sitespringboot.model.Cart;
import com.example.sitespringboot.model.Order;
import com.example.sitespringboot.model.User;
import com.example.sitespringboot.service.CartService;
import com.example.sitespringboot.service.OrderService;
import com.example.sitespringboot.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String checkout(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Cart cart = cartService.getOrCreateCart(user);

        if (cart == null || cart.getItems().isEmpty()) {
            return "redirect:/cart";
        }

        model.addAttribute("cart", cart);
        model.addAttribute("user", user);
        return "checkout";
    }

    @PostMapping("/process")
    public String processOrder(HttpSession session, RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        try {
            Order order = orderService.createOrder(user);
            redirectAttributes.addFlashAttribute("orderNumber", order.getOrderNumber());
            redirectAttributes.addFlashAttribute("success", 
                "Siparişiniz başarıyla oluşturuldu! Sipariş numaranız: " + order.getOrderNumber());
            return "redirect:/checkout/success";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Sipariş işlemi başarısız: " + e.getMessage());
            return "redirect:/checkout";
        }
    }

    @GetMapping("/success")
    public String success(Model model, RedirectAttributes redirectAttributes) {
        String orderNumber = (String) redirectAttributes.getFlashAttributes().get("orderNumber");
        if (orderNumber != null) {
            model.addAttribute("orderNumber", orderNumber);
        }
        return "checkout-success";
    }
} 