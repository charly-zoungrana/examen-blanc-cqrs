package net.zoungrana.orderservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddOrderLineCommand {
    @TargetAggregateIdentifier
    private String id;
    private String orderId;
    private int quantite;
    private double prixUnitaire;
    private double remise;
    private String productId;
}
