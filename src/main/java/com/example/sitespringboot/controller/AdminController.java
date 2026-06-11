package com.example.sitespringboot.controller;

import com.example.sitespringboot.model.User;
import com.example.sitespringboot.model.Product;
import com.example.sitespringboot.service.UserService;
import com.example.sitespringboot.service.ProductService;
import com.example.sitespringboot.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }
        
        // İstatistikleri ekle
        model.addAttribute("user", user);
        model.addAttribute("userCount", userService.getAllUsers().size());
        model.addAttribute("productCount", productService.getAllProducts().size());
        model.addAttribute("orderCount", 0); // Sipariş sistemi henüz eklenmedi
        
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String listUsers(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }

    @GetMapping("/users/edit/{id}")
    public String editUserForm(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }
        User userToEdit = userService.getUserById(id);
        if (userToEdit == null) {
            return "redirect:/admin/users";
        }
        model.addAttribute("user", userToEdit);
        return "admin/edit-user";
    }

    @PostMapping("/users/edit/{id}")
    public String updateUser(@PathVariable Long id,
                           @ModelAttribute User user,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        User adminUser = (User) session.getAttribute("user");
        if (adminUser == null || !"ADMIN".equals(adminUser.getRole())) {
            return "redirect:/user/login";
        }

        try {
            user.setId(id);
            userService.updateUser(user);
            redirectAttributes.addFlashAttribute("success", "Kullanıcı başarıyla güncellendi.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }

        try {
            // Admin kullanıcısını silmeye çalışıyorsa engelle
            User userToDelete = userService.getUserById(id);
            if (userToDelete != null && "ADMIN".equals(userToDelete.getRole())) {
                redirectAttributes.addFlashAttribute("error", "Admin kullanıcısı silinemez.");
                return "redirect:/admin/users";
            }

            userService.deleteUser(id);
            redirectAttributes.addFlashAttribute("success", "Kullanıcı başarıyla silindi.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Kullanıcı silinirken bir hata oluştu.");
        }
        return "redirect:/admin/users";
    }

    @GetMapping("/products")
    public String listProducts(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }
        model.addAttribute("products", productService.getAllProducts());
        return "admin/products";
    }

    @GetMapping("/products/add")
    public String addProductForm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }
        model.addAttribute("product", new Product());
        return "admin/add-product";
    }

    @PostMapping("/products/add")
    public String addProduct(@ModelAttribute Product product,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }

        // Fotoğraf URL'si kontrolü
        if (product.getImageUrl() == null || product.getImageUrl().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Lütfen bir fotoğraf seçin.");
            return "redirect:/admin/products/add";
        }

        productService.saveProduct(product);
        redirectAttributes.addFlashAttribute("success", "Ürün başarıyla eklendi.");
        return "redirect:/admin/products";
    }

    @GetMapping("/products/edit/{id}")
    public String editProductForm(@PathVariable Long id,
                                HttpSession session,
                                Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }

        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/admin/products";
        }

        model.addAttribute("product", product);
        return "admin/edit-product";
    }

    @PostMapping("/products/edit/{id}")
    public String updateProduct(@PathVariable Long id,
                              @ModelAttribute Product product,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }

        Product existingProduct = productService.getProductById(id);
        if (existingProduct == null) {
            redirectAttributes.addFlashAttribute("error", "Ürün bulunamadı.");
            return "redirect:/admin/products";
        }

        // Mevcut ürünün bilgilerini koru
        product.setId(id);
        if (product.getImageUrl() == null || product.getImageUrl().isEmpty()) {
            product.setImageUrl(existingProduct.getImageUrl());
        }

        productService.saveProduct(product);
        redirectAttributes.addFlashAttribute("success", "Ürün başarıyla güncellendi.");
        return "redirect:/admin/products";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }

        productService.deleteProduct(id);
        redirectAttributes.addFlashAttribute("success", "Ürün başarıyla silindi.");
        return "redirect:/admin/products";
    }

    @GetMapping("/orders")
    public String listOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }
        model.addAttribute("orders", orderService.getAllOrders());
        model.addAttribute("page", "orders");
        return "admin/orders";
    }

    @GetMapping("/orders/{id}")
    public String orderDetail(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }
        model.addAttribute("order", orderService.getOrderById(id));
        model.addAttribute("page", "order-detail");
        return "admin/order-detail";
    }

    @PostMapping("/orders/{id}/status")
    public String updateOrderStatus(@PathVariable Long id,
                                    @RequestParam String status,
                                    HttpSession session,
                                    RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/user/login";
        }
        try {
            orderService.updateOrderStatus(id, status);
            redirectAttributes.addFlashAttribute("success", "Sipariş durumu güncellendi.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Sipariş durumu güncellenemedi: " + e.getMessage());
        }
        return "redirect:/admin/orders/" + id;
    }
} 