package com.proyectojane.productosss.controller;

import com.proyectojane.productosss.model.Product;
import com.proyectojane.productosss.service.ProductService;
import io.swagger.v3.oas.annotations.Operation; // <--- Importar
import io.swagger.v3.oas.annotations.tags.Tag; // <--- Importar
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
@Tag(name = "Controlador de Productos", description = "Operaciones para ver, crear y editar productos") // <--- Título de la sección
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    @Operation(summary = "Obtener todos los productos", description = "Devuelve la lista completa de bebidas y abarrotes") // <--- Descripción
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto por ID", description = "Devuelve un único producto según su ID")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo producto", description = "Guarda un nuevo producto en la base de datos")
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        try {
            return ResponseEntity.ok(productService.createProduct(product));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ... Repite @Operation para PUT y DELETE si quieres ...
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto", description = "Modifica stock, precio o nombre de un producto existente")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product detalles) {
        Product actualizado = productService.updateProduct(id, detalles);
        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", description = "Borra un producto del sistema")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        boolean eliminado = productService.deleteProduct(id);
        if (eliminado) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}