package net.zoungrana.inventoryservice.commands.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.inventoryservice.commands.commands.CreateProductCommand;
import net.zoungrana.inventoryservice.commands.commands.DeleteProductCommand;
import net.zoungrana.inventoryservice.commands.commands.UpdateProductCommand;
import net.zoungrana.inventoryservice.commands.dtos.CreateProductRequestDTO;
import net.zoungrana.inventoryservice.commands.dtos.UpdateProductRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/products/commands")
@RequiredArgsConstructor
@Tag(name = "Product Commands", description = "API pour les commandes sur les produits")
public class ProductCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    @Operation(summary = "Créer un nouveau produit", description = "Crée un nouveau produit avec les informations fournies")
    public CompletableFuture<ResponseEntity<String>> createProduct(@RequestBody CreateProductRequestDTO requestDTO) {
        String productId = UUID.randomUUID().toString();
        CreateProductCommand command = new CreateProductCommand(
                productId,
                requestDTO.getNom(),
                requestDTO.getPrix(),
                requestDTO.getQuantiteStock(),
                requestDTO.getEtat(),
                requestDTO.getCategoryId()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok(productId))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }

    @PutMapping("/update")
    @Operation(summary = "Mettre à jour un produit", description = "Met à jour les informations d'un produit existant")
    public CompletableFuture<ResponseEntity<String>> updateProduct(@RequestBody UpdateProductRequestDTO requestDTO) {
        UpdateProductCommand command = new UpdateProductCommand(
                requestDTO.getId(),
                requestDTO.getNom(),
                requestDTO.getPrix(),
                requestDTO.getQuantiteStock(),
                requestDTO.getEtat(),
                requestDTO.getCategoryId()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Produit mis à jour avec succès"))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer un produit", description = "Supprime un produit par son ID")
    public CompletableFuture<ResponseEntity<String>> deleteProduct(@PathVariable("id") String id) {
        DeleteProductCommand command = new DeleteProductCommand(id);
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Produit supprimé avec succès"))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }
}
