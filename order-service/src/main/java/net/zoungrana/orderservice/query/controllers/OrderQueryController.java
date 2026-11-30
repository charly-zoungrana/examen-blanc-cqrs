package net.zoungrana.orderservice.query.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.orderservice.query.entities.OrderLine;
import net.zoungrana.orderservice.model.OrderModel;
import net.zoungrana.orderservice.query.repositories.OrderLineRepository;
import net.zoungrana.orderservice.query.services.OrderQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders/queries")
@RequiredArgsConstructor
@Tag(name = "Order Queries", description = "API pour les requêtes sur les commandes")
public class OrderQueryController {

    private final OrderQueryService orderQueryService;
    private final OrderLineRepository orderLineRepository;

    @GetMapping("/all")
    @Operation(summary = "Récupérer toutes les commandes", description = "Retourne la liste de toutes les commandes")
    public ResponseEntity<List<OrderModel>> getAllOrders() {
        return ResponseEntity.ok(orderQueryService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une commande par ID", description = "Retourne une commande par son ID")
    public ResponseEntity<OrderModel> getOrderById(@PathVariable("id") String id) {
        return orderQueryService.findByOrderId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Récupérer les commandes d'un client", description = "Retourne les commandes d'un client")
    public ResponseEntity<List<OrderModel>> getOrdersByCustomer(@PathVariable("customerId") String customerId) {
        return ResponseEntity.ok(orderQueryService.findByCustomerId(customerId));
    }

    @GetMapping("/{orderId}/lines")
    @Operation(summary = "Récupérer les lignes de commande", description = "Retourne les lignes d'une commande")
    public ResponseEntity<List<OrderLine>> getOrderLines(@PathVariable("orderId") String orderId) {
        return ResponseEntity.ok(orderLineRepository.findByOrderId(orderId));
    }
}
