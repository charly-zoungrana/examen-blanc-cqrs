package net.zoungrana.orderservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.zoungrana.orderservice.enums.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOrderStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private OrderStatus statut;
}
