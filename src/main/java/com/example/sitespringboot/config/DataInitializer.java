package com.example.sitespringboot.config;

import com.example.sitespringboot.model.Product;
import com.example.sitespringboot.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            Product p1 = new Product();
            p1.setName("Asus ROG Strix");
            p1.setDescription("Yüksek performanslı oyuncu bilgisayarı, RTX 4070, 32GB RAM.");
            p1.setPrice(65000.0);
            p1.setStock(15);
            p1.setCategory("Bilgisayar");
            p1.setImageUrl("https://images.unsplash.com/photo-1593640408182-31c70c8268f5?w=800&q=80");

            Product p2 = new Product();
            p2.setName("iPhone 15 Pro");
            p2.setDescription("Titanyum kasa, A17 Pro çip, gelişmiş kamera sistemi.");
            p2.setPrice(75000.0);
            p2.setStock(20);
            p2.setCategory("Telefon");
            p2.setImageUrl("https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=800&q=80");

            Product p3 = new Product();
            p3.setName("Sony WH-1000XM5");
            p3.setDescription("Aktif gürültü engelleme özellikli kablosuz kulaklık.");
            p3.setPrice(12000.0);
            p3.setStock(30);
            p3.setCategory("Kulaklık");
            p3.setImageUrl("https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?w=800&q=80");

            Product p4 = new Product();
            p4.setName("Samsung Odyssey G9");
            p4.setDescription("49 inç kavisli oyuncu monitörü, 240Hz, 1ms.");
            p4.setPrice(45000.0);
            p4.setStock(10);
            p4.setCategory("Monitör");
            p4.setImageUrl("https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=800&q=80");

            Product p5 = new Product();
            p5.setName("Apple Watch Ultra 2");
            p5.setDescription("Ekstrem sporlar için tasarlanmış, dayanıklı akıllı saat.");
            p5.setPrice(40000.0);
            p5.setStock(25);
            p5.setCategory("Akıllı Saat");
            p5.setImageUrl("https://images.unsplash.com/photo-1434493789847-2f02dc6ca35d?w=800&q=80");

            Product p6 = new Product();
            p6.setName("MacBook Pro 16\"");
            p6.setDescription("Apple M3 Max çip, 128GB RAM, 8TB SSD, profesyoneller için.");
            p6.setPrice(150000.0);
            p6.setStock(5);
            p6.setCategory("Bilgisayar");
            p6.setImageUrl("https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=800&q=80");

            productRepository.saveAll(Arrays.asList(p1, p2, p3, p4, p5, p6));
            
            System.out.println("Örnek elektronik ürünler veri tabanına eklendi!");
        }
    }
}
