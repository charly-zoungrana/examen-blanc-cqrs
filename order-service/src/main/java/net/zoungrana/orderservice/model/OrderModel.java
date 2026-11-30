package net.zoungrana.orderservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.zoungrana.orderservice.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

/** Enriched API response; deliberately not persisted. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderModel {
    private String orderId;
    private LocalDate dateCommande;
    private LocalDate dateLivraison;
    private String adresseLivraison;
    private OrderStatus statut;
    private String customerId;
    private Customer customer;
    private List<OrderLineModel> lines;
}
