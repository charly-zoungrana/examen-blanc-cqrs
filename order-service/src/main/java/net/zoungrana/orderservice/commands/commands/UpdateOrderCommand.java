package net.zoungrana.orderservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOrderCommand {
    @TargetAggregateIdentifier
    private String id;
    private LocalDate dateLivraison;
    private String adresseLivraison;
}
