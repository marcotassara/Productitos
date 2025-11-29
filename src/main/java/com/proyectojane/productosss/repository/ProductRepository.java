package com.proyectojane.productosss.repository;

import com.proyectojane.productosss.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Aquí tienes todo el CRUD básico gratis gracias a Spring Data
}