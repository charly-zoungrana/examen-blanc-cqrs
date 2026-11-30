package net.zoungrana.orderservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderCommand {
    @TargetAggregateIdentifier
    private String id;
    private LocalDate dateCommande;
    private LocalDate dateLivraison;
    private String adresseLivraison;
    private String customerId;
    private List<CreateOrderLineCommand> orderLines;
}
