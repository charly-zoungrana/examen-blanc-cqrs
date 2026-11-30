package net.zoungrana.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCategoryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String description;
}
