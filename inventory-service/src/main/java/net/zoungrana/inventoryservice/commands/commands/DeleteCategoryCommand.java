package net.zoungrana.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeleteCategoryCommand {
    @TargetAggregateIdentifier
    private String id;
}
