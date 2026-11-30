package net.zoungrana.inventoryservice.commands.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.inventoryservice.commands.commands.CreateCategoryCommand;
import net.zoungrana.inventoryservice.commands.commands.DeleteCategoryCommand;
import net.zoungrana.inventoryservice.commands.commands.UpdateCategoryCommand;
import net.zoungrana.inventoryservice.commands.dtos.CreateCategoryRequestDTO;
import net.zoungrana.inventoryservice.commands.dtos.UpdateCategoryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/categories/commands")
@RequiredArgsConstructor
@Tag(name = "Category Commands", description = "API pour les commandes sur les catégories")
public class CategoryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    @Operation(summary = "Créer une nouvelle catégorie", description = "Crée une nouvelle catégorie avec les informations fournies")
    public CompletableFuture<ResponseEntity<String>> createCategory(@RequestBody CreateCategoryRequestDTO requestDTO) {
        String categoryId = UUID.randomUUID().toString();
        CreateCategoryCommand command = new CreateCategoryCommand(
                categoryId,
                requestDTO.getNom(),
                requestDTO.getDescription()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok(categoryId))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }

    @PutMapping("/update")
    @Operation(summary = "Mettre à jour une catégorie", description = "Met à jour les informations d'une catégorie existante")
    public CompletableFuture<ResponseEntity<String>> updateCategory(@RequestBody UpdateCategoryRequestDTO requestDTO) {
        UpdateCategoryCommand command = new UpdateCategoryCommand(
                requestDTO.getId(),
                requestDTO.getNom(),
                requestDTO.getDescription()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Catégorie mise à jour avec succès"))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer une catégorie", description = "Supprime une catégorie par son ID")
    public CompletableFuture<ResponseEntity<String>> deleteCategory(@PathVariable("id") String id) {
        DeleteCategoryCommand command = new DeleteCategoryCommand(id);
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Catégorie supprimée avec succès"))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }
}
