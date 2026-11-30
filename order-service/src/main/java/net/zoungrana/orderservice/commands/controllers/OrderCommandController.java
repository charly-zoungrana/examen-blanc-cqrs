package net.zoungrana.orderservice.commands.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.orderservice.commands.commands.CreateOrderCommand;
import net.zoungrana.orderservice.commands.commands.UpdateOrderCommand;
import net.zoungrana.orderservice.commands.commands.UpdateOrderStatusCommand;
import net.zoungrana.orderservice.commands.dtos.CreateOrderRequestDTO;
import net.zoungrana.orderservice.commands.dtos.UpdateOrderRequestDTO;
import net.zoungrana.orderservice.commands.dtos.UpdateOrderStatusRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders/commands")
@RequiredArgsConstructor
@Tag(name = "Order Commands", description = "API pour les commandes sur les commandes")
public class OrderCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    @Operation(summary = "Créer une nouvelle commande", description = "Crée une nouvelle commande avec les informations fournies")
    public CompletableFuture<ResponseEntity<String>> createOrder(@RequestBody CreateOrderRequestDTO requestDTO) {
        String orderId = UUID.randomUUID().toString();
        
        var orderLines = requestDTO.getOrderLines().stream()
                .map(dto -> new net.zoungrana.orderservice.commands.commands.CreateOrderLineCommand(
                        dto.getQuantite(),
                        dto.getPrixUnitaire(),
                        dto.getRemise(),
                        dto.getProductId()
                ))
                .collect(Collectors.toList());

        CreateOrderCommand command = new CreateOrderCommand(
                orderId,
                requestDTO.getDateCommande() != null ? requestDTO.getDateCommande() : LocalDate.now(),
                requestDTO.getDateLivraison(),
                requestDTO.getAdresseLivraison(),
                requestDTO.getCustomerId(),
                orderLines
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok(orderId))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }

    @PutMapping("/update")
    @Operation(summary = "Mettre à jour une commande", description = "Met à jour les informations d'une commande existante")
    public CompletableFuture<ResponseEntity<String>> updateOrder(@RequestBody UpdateOrderRequestDTO requestDTO) {
        UpdateOrderCommand command = new UpdateOrderCommand(
                requestDTO.getId(),
                requestDTO.getDateLivraison(),
                requestDTO.getAdresseLivraison()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Commande mise à jour avec succès"))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }

    @PutMapping("/status")
    @Operation(summary = "Mettre à jour le statut d'une commande", description = "Met à jour le statut d'une commande")
    public CompletableFuture<ResponseEntity<String>> updateOrderStatus(@RequestBody UpdateOrderStatusRequestDTO requestDTO) {
        UpdateOrderStatusCommand command = new UpdateOrderStatusCommand(
                requestDTO.getId(),
                requestDTO.getStatut()
        );
        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Statut de la commande mis à jour avec succès"))
                .exceptionally(ex -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage()));
    }
}
