package net.zoungrana.orderservice.commands.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderLineRequestDTO {
    private int quantite;
    private double prixUnitaire;
    private double remise;
    private String productId;
}
