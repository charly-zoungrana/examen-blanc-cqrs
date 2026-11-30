package net.zoungrana.orderservice.query.services;

import lombok.RequiredArgsConstructor;
import net.zoungrana.orderservice.clients.CustomerClient;
import net.zoungrana.orderservice.clients.ProductClient;
import net.zoungrana.orderservice.model.Customer;
import net.zoungrana.orderservice.model.OrderLineModel;
import net.zoungrana.orderservice.model.OrderModel;
import net.zoungrana.orderservice.model.Product;
import net.zoungrana.orderservice.query.entities.Order;
import net.zoungrana.orderservice.query.entities.OrderLine;
import net.zoungrana.orderservice.query.repositories.OrderLineRepository;
import net.zoungrana.orderservice.query.repositories.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderQueryService {
    private final OrderRepository orderRepository;
    private final OrderLineRepository orderLineRepository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;

    public List<OrderModel> findAll() {
        return orderRepository.findAll().stream().map(this::toModel).toList();
    }

    public Optional<OrderModel> findByOrderId(String orderId) {
        return orderRepository.findByOrderId(orderId).map(this::toModel);
    }

    public List<OrderModel> findByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId).stream().map(this::toModel).toList();
    }

    private OrderModel toModel(Order order) {
        Customer customer = customerClient.findById(order.getCustomerId());
        List<OrderLineModel> lines = orderLineRepository.findByOrderId(order.getOrderId())
                .stream()
                .map(this::toModel)
                .toList();

        return new OrderModel(
                order.getOrderId(),
                order.getDateCommande(),
                order.getDateLivraison(),
                order.getAdresseLivraison(),
                order.getStatut(),
                order.getCustomerId(),
                customer,
                lines
        );
    }

    private OrderLineModel toModel(OrderLine line) {
        Product product = productClient.findById(line.getProductId());
        return new OrderLineModel(
                line.getOrderLineId(),
                line.getQuantite(),
                line.getPrixUnitaire(),
                line.getRemise(),
                product
        );
    }
}
