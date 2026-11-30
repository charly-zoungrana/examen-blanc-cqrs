package net.zoungrana.inventoryservice.query.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.inventoryservice.query.entities.Category;
import net.zoungrana.inventoryservice.query.repositories.CategoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories/queries")
@RequiredArgsConstructor
@Tag(name = "Category Queries", description = "API pour les requêtes sur les catégories")
public class CategoryQueryController {

    private final CategoryRepository categoryRepository;

    @GetMapping("/all")
    @Operation(summary = "Récupérer toutes les catégories", description = "Retourne la liste de toutes les catégories")
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(categoryRepository.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une catégorie par ID", description = "Retourne une catégorie par son ID")
    public ResponseEntity<Category> getCategoryById(@PathVariable("id") String id) {
        return categoryRepository.findByCategoryId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
