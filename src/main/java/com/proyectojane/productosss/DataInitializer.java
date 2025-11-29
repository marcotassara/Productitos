package com.proyectojane.productosss;

import com.proyectojane.productosss.model.Product;
import com.proyectojane.productosss.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {

            repository.deleteAll();

            System.out.println(">>> 🚀 Cargando catálogo limpio...");
            
            if (repository.count() == 0) {
                System.out.println(">>> 🚀 Cargando catálogo con tus imágenes locales...");

                // 1. Coca-Cola 1.25L
                Product p1 = new Product();
                p1.setName("Coca-Cola 1.25L"); 
                p1.setCategory("Bebidas"); 
                p1.setPrice(1200); 
                p1.setStock(20);
                // 👇 MAGIA: La ruta empieza con /images/ y el nombre EXACTO del archivo
                p1.setImage("/images/coca-cola1.25L.jpg"); 

                // 2. Score
                Product p2 = new Product();
                p2.setName("Score 591ML"); 
                p2.setCategory("Energéticas"); 
                p2.setPrice(1500); 
                p2.setStock(20);
                p2.setImage("/images/score591ML.jpg");

                // 3. Fafita
                Product p3 = new Product();
                p3.setName("Fafita"); 
                p3.setCategory("Jugos"); 
                p3.setPrice(800); 
                p3.setStock(50);
                p3.setImage("/images/fafita.webp");
                
                // 4. Kem
                Product p4 = new Product();
                p4.setName("Kem Piña 2.5L"); 
                p4.setCategory("Bebidas"); 
                p4.setPrice(1700); 
                p4.setStock(15);
                p4.setImage("/images/Kem2.5L.jpg");

                repository.saveAll(Arrays.asList(p1, p2, p3, p4));
            }
        };
    }
}