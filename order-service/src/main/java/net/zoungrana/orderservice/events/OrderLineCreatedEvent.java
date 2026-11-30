package net.zoungrana.orderservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderLineCreatedEvent {
    private String id;
    private String orderId;
    private int quantite;
    private double prixUnitaire;
    private double remise;
    private String productId;
}
