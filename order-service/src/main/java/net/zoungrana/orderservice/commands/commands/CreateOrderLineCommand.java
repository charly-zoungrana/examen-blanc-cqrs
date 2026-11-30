package net.zoungrana.orderservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderLineCommand {
    private int quantite;
    private double prixUnitaire;
    private double remise;
    private String productId;
}
