package net.zoungrana.inventoryservice.query.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.inventoryservice.query.entities.Product;
import net.zoungrana.inventoryservice.query.repositories.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products/queries")
@RequiredArgsConstructor
@Tag(name = "Product Queries", description = "API pour les requêtes sur les produits")
public class ProductQueryController {

    private final ProductRepository productRepository;

    @GetMapping("/all")
    @Operation(summary = "Récupérer tous les produits", description = "Retourne la liste de tous les produits")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productRepository.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un produit par ID", description = "Retourne un produit par son ID")
    public ResponseEntity<Product> getProductById(@PathVariable("id") String id) {
        return productRepository.findByProductId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Récupérer les produits par catégorie", description = "Retourne les produits d'une catégorie")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable("categoryId") String categoryId) {
        return ResponseEntity.ok(productRepository.findByCategoryId(categoryId));
    }
}
