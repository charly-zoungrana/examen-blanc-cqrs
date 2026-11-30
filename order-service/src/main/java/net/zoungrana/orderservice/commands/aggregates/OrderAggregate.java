package net.zoungrana.orderservice.commands.aggregates;

import net.zoungrana.orderservice.commands.commands.*;
import net.zoungrana.orderservice.enums.OrderStatus;
import net.zoungrana.orderservice.events.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private String id;
    private LocalDate dateCommande;
    private LocalDate dateLivraison;
    private String adresseLivraison;
    private OrderStatus statut;
    private String customerId;
    private List<OrderLineCreatedEvent> orderLines;

    public OrderAggregate() {
        this.orderLines = new ArrayList<>();
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        List<OrderLineCreatedEvent> lines = new ArrayList<>();
        if (command.getOrderLines() != null) {
            int index = 0;
            for (CreateOrderLineCommand lineCmd : command.getOrderLines()) {
                lines.add(new OrderLineCreatedEvent(
                        UUID.randomUUID().toString(),
                        command.getId(),
                        lineCmd.getQuantite(),
                        lineCmd.getPrixUnitaire(),
                        lineCmd.getRemise(),
                        lineCmd.getProductId()
                ));
                index++;
            }
        }
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getId(),
                command.getDateCommande(),
                command.getDateLivraison(),
                command.getAdresseLivraison(),
                OrderStatus.CREE,
                command.getCustomerId(),
                lines
        ));
    }

    @CommandHandler
    public void handle(UpdateOrderCommand command) {
        AggregateLifecycle.apply(new OrderUpdatedEvent(
                command.getId(),
                command.getDateLivraison(),
                command.getAdresseLivraison()
        ));
    }

    @CommandHandler
    public void handle(UpdateOrderStatusCommand command) {
        AggregateLifecycle.apply(new OrderStatusUpdatedEvent(
                command.getId(),
                command.getStatut()
        ));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.id = event.getId();
        this.dateCommande = event.getDateCommande();
        this.dateLivraison = event.getDateLivraison();
        this.adresseLivraison = event.getAdresseLivraison();
        this.statut = event.getStatut();
        this.customerId = event.getCustomerId();
        this.orderLines = event.getOrderLines();
    }

    @EventSourcingHandler
    public void on(OrderUpdatedEvent event) {
        this.dateLivraison = event.getDateLivraison();
        this.adresseLivraison = event.getAdresseLivraison();
    }

    @EventSourcingHandler
    public void on(OrderStatusUpdatedEvent event) {
        this.statut = event.getStatut();
    }
}
