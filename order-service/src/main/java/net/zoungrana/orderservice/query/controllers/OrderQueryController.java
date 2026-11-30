package net.zoungrana.orderservice.query.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.orderservice.query.entities.Order;
import net.zoungrana.orderservice.query.entities.OrderLine;
import net.zoungrana.orderservice.query.repositories.OrderLineRepository;
import net.zoungrana.orderservice.query.repositories.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders/queries")
@RequiredArgsConstructor
@Tag(name = "Order Queries", description = "API pour les requêtes sur les commandes")
public class OrderQueryController {

    private final OrderRepository orderRepository;
    private final OrderLineRepository orderLineRepository;

    @GetMapping("/all")
    @Operation(summary = "Récupérer toutes les commandes", description = "Retourne la liste de toutes les commandes")
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderRepository.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une commande par ID", description = "Retourne une commande par son ID")
    public ResponseEntity<Order> getOrderById(@PathVariable String id) {
        return orderRepository.findByOrderId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Récupérer les commandes d'un client", description = "Retourne les commandes d'un client")
    public ResponseEntity<List<Order>> getOrdersByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(orderRepository.findByCustomerId(customerId));
    }

    @GetMapping("/{orderId}/lines")
    @Operation(summary = "Récupérer les lignes de commande", description = "Retourne les lignes d'une commande")
    public ResponseEntity<List<OrderLine>> getOrderLines(@PathVariable String orderId) {
        return ResponseEntity.ok(orderLineRepository.findByOrderId(orderId));
    }
}
