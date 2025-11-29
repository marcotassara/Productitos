package com.proyectojane.productosss.service;

import com.proyectojane.productosss.model.Product;
import com.proyectojane.productosss.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // 1. Obtener todos
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 2. Obtener por ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // 3. Crear producto (Aquí podrías validar que el precio no sea negativo, por ejemplo)
    public Product createProduct(Product product) {
        if (product.getPrice() < 0) {
            throw new RuntimeException("El precio no puede ser negativo, mi rey");
        }
        return productRepository.save(product);
    }

    // 4. Actualizar producto (Lógica de negocio pura)
    public Product updateProduct(Long id, Product detalles) {
        return productRepository.findById(id)
                .map(prod -> {
                    prod.setName(detalles.getName());
                    prod.setCategory(detalles.getCategory());
                    prod.setImage(detalles.getImage());
                    prod.setPrice(detalles.getPrice());
                    prod.setStock(detalles.getStock());
                    return productRepository.save(prod);
                })
                .orElse(null); // O lanzar una excepción personalizada
    }

    // 5. Eliminar
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
}