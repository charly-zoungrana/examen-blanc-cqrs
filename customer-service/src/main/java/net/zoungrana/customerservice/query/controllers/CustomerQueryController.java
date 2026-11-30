package net.zoungrana.customerservice.query.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.customerservice.query.entities.Customer;
import net.zoungrana.customerservice.query.repositories.CustomerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers/queries")
@RequiredArgsConstructor
@Tag(name = "Customer Queries", description = "API pour les requêtes sur les clients")
public class CustomerQueryController {

    private final CustomerRepository customerRepository;

    @GetMapping("/all")
    @Operation(summary = "Récupérer tous les clients", description = "Retourne la liste de tous les clients")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerRepository.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un client par ID", description = "Retourne un client par son ID")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") String id) {
        return customerRepository.findByCustomerId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
