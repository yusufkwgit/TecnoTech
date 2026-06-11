package com.example.sitespringboot.service;

import com.example.sitespringboot.model.User;
import com.example.sitespringboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void init() {
        // Varsayılan admin kullanıcısı oluştur
        if (userRepository.findByUsername("admin") == null) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setEmail("admin@muzikmagazasi.com");
            admin.setFirstName("Admin");
            admin.setLastName("Kullanıcısı");
            admin.setRole("ADMIN");
            userRepository.save(admin);
        }
    }

    public User register(User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("Bu kullanıcı adı zaten kullanılıyor.");
        }
        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Bu e-posta adresi zaten kullanılıyor.");
        }
        return userRepository.save(user);
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("Kullanıcı adı veya şifre hatalı.");
        }
        return user;
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User updateUser(User user) {
        User existingUser = userRepository.findById(user.getId()).orElse(null);
        if (existingUser == null) {
            throw new RuntimeException("Kullanıcı bulunamadı.");
        }

        // Şifre değişikliği kontrolü
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            user.setPassword(existingUser.getPassword());
        }

        // Kullanıcı adı ve email kontrolü
        User existingUsername = userRepository.findByUsername(user.getUsername());
        if (existingUsername != null && !existingUsername.getId().equals(user.getId())) {
            throw new RuntimeException("Bu kullanıcı adı zaten kullanılıyor.");
        }

        User existingEmail = userRepository.findByEmail(user.getEmail());
        if (existingEmail != null && !existingEmail.getId().equals(user.getId())) {
            throw new RuntimeException("Bu e-posta adresi zaten kullanılıyor.");
        }

        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
} 