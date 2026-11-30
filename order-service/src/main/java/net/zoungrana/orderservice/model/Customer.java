package net.zoungrana.orderservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Read-only representation returned by customer-service. Not a JPA entity. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    private Long id;
    private String customerId;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}
