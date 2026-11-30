package net.zoungrana.customerservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCustomerCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}
