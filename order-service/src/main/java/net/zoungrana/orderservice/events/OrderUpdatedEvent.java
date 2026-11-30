package net.zoungrana.orderservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderUpdatedEvent {
    private String id;
    private LocalDate dateLivraison;
    private String adresseLivraison;
}
