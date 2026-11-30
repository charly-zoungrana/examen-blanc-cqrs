package net.zoungrana.inventoryservice.commands.aggregates;

import net.zoungrana.inventoryservice.commands.commands.CreateProductCommand;
import net.zoungrana.inventoryservice.commands.commands.DeleteProductCommand;
import net.zoungrana.inventoryservice.commands.commands.UpdateProductCommand;
import net.zoungrana.inventoryservice.enums.ProductState;
import net.zoungrana.inventoryservice.events.ProductCreatedEvent;
import net.zoungrana.inventoryservice.events.ProductDeletedEvent;
import net.zoungrana.inventoryservice.events.ProductUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class ProductAggregate {

    @AggregateIdentifier
    private String id;
    private String nom;
    private double prix;
    private int quantiteStock;
    private ProductState etat;
    private String categoryId;

    public ProductAggregate() {
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrix(),
                command.getQuantiteStock(),
                command.getEtat(),
                command.getCategoryId()
        ));
    }

    @CommandHandler
    public void handle(UpdateProductCommand command) {
        AggregateLifecycle.apply(new ProductUpdatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrix(),
                command.getQuantiteStock(),
                command.getEtat(),
                command.getCategoryId()
        ));
    }

    @CommandHandler
    public void handle(DeleteProductCommand command) {
        AggregateLifecycle.apply(new ProductDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.id = event.getId();
        this.nom = event.getNom();
        this.prix = event.getPrix();
        this.quantiteStock = event.getQuantiteStock();
        this.etat = event.getEtat();
        this.categoryId = event.getCategoryId();
    }

    @EventSourcingHandler
    public void on(ProductUpdatedEvent event) {
        this.nom = event.getNom();
        this.prix = event.getPrix();
        this.quantiteStock = event.getQuantiteStock();
        this.etat = event.getEtat();
        this.categoryId = event.getCategoryId();
    }

    @EventSourcingHandler
    public void on(ProductDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}
