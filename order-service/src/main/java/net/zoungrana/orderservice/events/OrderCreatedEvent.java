package net.zoungrana.orderservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.zoungrana.orderservice.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent {
    private String id;
    private LocalDate dateCommande;
    private LocalDate dateLivraison;
    private String adresseLivraison;
    private OrderStatus statut;
    private String customerId;
    private List<OrderLineCreatedEvent> orderLines;
}
