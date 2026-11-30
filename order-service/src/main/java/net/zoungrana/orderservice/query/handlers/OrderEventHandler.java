package net.zoungrana.orderservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.zoungrana.orderservice.events.*;
import net.zoungrana.orderservice.query.entities.Order;
import net.zoungrana.orderservice.query.entities.OrderLine;
import net.zoungrana.orderservice.query.repositories.OrderLineRepository;
import net.zoungrana.orderservice.query.repositories.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventHandler {

    private final OrderRepository orderRepository;
    private final OrderLineRepository orderLineRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @EventHandler
    public void on(OrderCreatedEvent event) {
        log.info("Handling OrderCreatedEvent: {}", event);
        Order order = new Order();
        order.setOrderId(event.getId());
        order.setDateCommande(event.getDateCommande());
        order.setDateLivraison(event.getDateLivraison());
        order.setAdresseLivraison(event.getAdresseLivraison());
        order.setStatut(event.getStatut());
        order.setCustomerId(event.getCustomerId());
        orderRepository.save(order);

        // Publier l'événement vers Kafka
        kafkaTemplate.send("order-events", event);
        log.info("OrderCreatedEvent published to Kafka topic: order-events");

        // Sauvegarder les lignes de commande
        if (event.getOrderLines() != null) {
            for (OrderLineCreatedEvent lineEvent : event.getOrderLines()) {
                OrderLine line = new OrderLine();
                line.setOrderLineId(lineEvent.getId());
                line.setOrderId(lineEvent.getOrderId());
                line.setQuantite(lineEvent.getQuantite());
                line.setPrixUnitaire(lineEvent.getPrixUnitaire());
                line.setRemise(lineEvent.getRemise());
                line.setProductId(lineEvent.getProductId());
                orderLineRepository.save(line);
            }
        }
    }

    @EventHandler
    public void on(OrderUpdatedEvent event) {
        log.info("Handling OrderUpdatedEvent: {}", event);
        Order order = orderRepository.findByOrderId(event.getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setDateLivraison(event.getDateLivraison());
        order.setAdresseLivraison(event.getAdresseLivraison());
        orderRepository.save(order);
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {
        log.info("Handling OrderStatusUpdatedEvent: {}", event);
        Order order = orderRepository.findByOrderId(event.getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatut(event.getStatut());
        orderRepository.save(order);
    }
}
