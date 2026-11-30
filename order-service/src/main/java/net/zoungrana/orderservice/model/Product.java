package net.zoungrana.orderservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Read-only representation returned by inventory-service. Not a JPA entity. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private Long id;
    private String productId;
    private String nom;
    private double prix;
    private int quantiteStock;
    private String etat;
    private String categoryId;
}
