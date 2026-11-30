package net.zoungrana.customerservice.commands.aggregates;

import net.zoungrana.customerservice.commands.commands.CreateCustomerCommand;
import net.zoungrana.customerservice.commands.commands.DeleteCustomerCommand;
import net.zoungrana.customerservice.commands.commands.UpdateCustomerCommand;
import net.zoungrana.customerservice.events.CustomerCreatedEvent;
import net.zoungrana.customerservice.events.CustomerDeletedEvent;
import net.zoungrana.customerservice.events.CustomerUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.UUID;

@Aggregate
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;

    public CustomerAggregate() {
    }

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getAdresse(),
                command.getEmail(),
                command.getTelephone()
        ));
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand command) {
        AggregateLifecycle.apply(new CustomerUpdatedEvent(
                command.getId(),
                command.getNom(),
                command.getAdresse(),
                command.getEmail(),
                command.getTelephone()
        ));
    }

    @CommandHandler
    public void handle(DeleteCustomerCommand command) {
        AggregateLifecycle.apply(new CustomerDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.id = event.getId();
        this.nom = event.getNom();
        this.adresse = event.getAdresse();
        this.email = event.getEmail();
        this.telephone = event.getTelephone();
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {
        this.nom = event.getNom();
        this.adresse = event.getAdresse();
        this.email = event.getEmail();
        this.telephone = event.getTelephone();
    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent event) {
        // Mark aggregate as deleted
        AggregateLifecycle.markDeleted();
    }
}
