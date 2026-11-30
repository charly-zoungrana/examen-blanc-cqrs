package net.zoungrana.analyticsservice.streams;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEventMessage {
    private String id;
    private String dateCommande;
    private String dateLivraison;
    private String adresseLivraison;
    private String statut;
    private String customerId;
    private List<OrderLineCreatedEventMessage> orderLines;
}
