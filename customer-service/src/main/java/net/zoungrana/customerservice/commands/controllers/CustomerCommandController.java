package net.zoungrana.customerservice.commands.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.customerservice.commands.commands.CreateCustomerCommand;
import net.zoungrana.customerservice.commands.commands.DeleteCustomerCommand;
import net.zoungrana.customerservice.commands.commands.UpdateCustomerCommand;
import net.zoungrana.customerservice.commands.dtos.CreateCustomerRequestDTO;
import net.zoungrana.customerservice.commands.dtos.UpdateCustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/customers/commands")
@RequiredArgsConstructor
@Tag(name = "Customer Commands", description = "API pour les commandes sur les clients")
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    @Operation(summary = "Créer un nouveau client", description = "Crée un nouveau client avec les informations fournies")
    public CompletableFuture<ResponseEntity<String>> createCustomer(@RequestBody CreateCustomerRequestDTO requestDTO) {
        String customerId = UUID.randomUUID().toString();
        CreateCustomerCommand command = new CreateCustomerCommand(
                customerId,
                requestDTO.getNom(),
                requestDTO.getAdresse(),
                requestDTO.getEmail(),
                requestDTO.getTelephone()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok(customerId))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }

    @PutMapping("/update")
    @Operation(summary = "Mettre à jour un client", description = "Met à jour les informations d'un client existant")
    public CompletableFuture<ResponseEntity<String>> updateCustomer(@RequestBody UpdateCustomerRequestDTO requestDTO) {
        UpdateCustomerCommand command = new UpdateCustomerCommand(
                requestDTO.getId(),
                requestDTO.getNom(),
                requestDTO.getAdresse(),
                requestDTO.getEmail(),
                requestDTO.getTelephone()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Client mis à jour avec succès"))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer un client", description = "Supprime un client par son ID")
    public CompletableFuture<ResponseEntity<String>> deleteCustomer(@PathVariable("id") String id) {
        DeleteCustomerCommand command = new DeleteCustomerCommand(id);
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Client supprimé avec succès"))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }
}
