package net.zoungrana.inventoryservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.zoungrana.inventoryservice.events.*;
import net.zoungrana.inventoryservice.query.entities.Category;
import net.zoungrana.inventoryservice.query.entities.Product;
import net.zoungrana.inventoryservice.query.repositories.CategoryRepository;
import net.zoungrana.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryEventHandler {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        log.info("Handling CategoryCreatedEvent: {}", event);
        Category category = new Category();
        category.setCategoryId(event.getId());
        category.setNom(event.getNom());
        category.setDescription(event.getDescription());
        categoryRepository.save(category);
    }

    @EventHandler
    public void on(CategoryUpdatedEvent event) {
        log.info("Handling CategoryUpdatedEvent: {}", event);
        Category category = categoryRepository.findByCategoryId(event.getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.setNom(event.getNom());
        category.setDescription(event.getDescription());
        categoryRepository.save(category);
    }

    @EventHandler
    public void on(CategoryDeletedEvent event) {
        log.info("Handling CategoryDeletedEvent: {}", event);
        Category category = categoryRepository.findByCategoryId(event.getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        categoryRepository.delete(category);
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        log.info("Handling ProductCreatedEvent: {}", event);
        Product product = new Product();
        product.setProductId(event.getId());
        product.setNom(event.getNom());
        product.setPrix(event.getPrix());
        product.setQuantiteStock(event.getQuantiteStock());
        product.setEtat(event.getEtat());
        product.setCategoryId(event.getCategoryId());
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductUpdatedEvent event) {
        log.info("Handling ProductUpdatedEvent: {}", event);
        Product product = productRepository.findByProductId(event.getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setNom(event.getNom());
        product.setPrix(event.getPrix());
        product.setQuantiteStock(event.getQuantiteStock());
        product.setEtat(event.getEtat());
        product.setCategoryId(event.getCategoryId());
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductDeletedEvent event) {
        log.info("Handling ProductDeletedEvent: {}", event);
        Product product = productRepository.findByProductId(event.getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(product);
    }
}
