package net.zoungrana.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.zoungrana.inventoryservice.enums.ProductState;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProductCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private double prix;
    private int quantiteStock;
    private ProductState etat;
    private String categoryId;
}
