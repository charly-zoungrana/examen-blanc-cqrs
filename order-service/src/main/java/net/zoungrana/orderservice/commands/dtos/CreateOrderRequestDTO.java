package net.zoungrana.orderservice.commands.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequestDTO {
    private LocalDate dateCommande;
    private LocalDate dateLivraison;
    private String adresseLivraison;
    private String customerId;
    private List<CreateOrderLineRequestDTO> orderLines;
}
