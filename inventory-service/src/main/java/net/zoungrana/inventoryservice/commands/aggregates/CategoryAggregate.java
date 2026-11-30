package net.zoungrana.inventoryservice.commands.aggregates;

import net.zoungrana.inventoryservice.commands.commands.CreateCategoryCommand;
import net.zoungrana.inventoryservice.commands.commands.DeleteCategoryCommand;
import net.zoungrana.inventoryservice.commands.commands.UpdateCategoryCommand;
import net.zoungrana.inventoryservice.events.CategoryCreatedEvent;
import net.zoungrana.inventoryservice.events.CategoryDeletedEvent;
import net.zoungrana.inventoryservice.events.CategoryUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CategoryAggregate {

    @AggregateIdentifier
    private String id;
    private String nom;
    private String description;

    public CategoryAggregate() {
    }

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand command) {
        AggregateLifecycle.apply(new CategoryCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getDescription()
        ));
    }

    @CommandHandler
    public void handle(UpdateCategoryCommand command) {
        AggregateLifecycle.apply(new CategoryUpdatedEvent(
                command.getId(),
                command.getNom(),
                command.getDescription()
        ));
    }

    @CommandHandler
    public void handle(DeleteCategoryCommand command) {
        AggregateLifecycle.apply(new CategoryDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        this.id = event.getId();
        this.nom = event.getNom();
        this.description = event.getDescription();
    }

    @EventSourcingHandler
    public void on(CategoryUpdatedEvent event) {
        this.nom = event.getNom();
        this.description = event.getDescription();
    }

    @EventSourcingHandler
    public void on(CategoryDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}
