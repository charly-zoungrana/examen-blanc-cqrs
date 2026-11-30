package net.zoungrana.customerservice.query.handlers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.zoungrana.customerservice.events.CustomerCreatedEvent;
import net.zoungrana.customerservice.events.CustomerDeletedEvent;
import net.zoungrana.customerservice.events.CustomerUpdatedEvent;
import net.zoungrana.customerservice.query.entities.Customer;
import net.zoungrana.customerservice.query.repositories.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerEventHandler {

    private final CustomerRepository customerRepository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        log.info("Handling CustomerCreatedEvent: {}", event);
        Customer customer = new Customer();
        customer.setCustomerId(event.getId());
        customer.setNom(event.getNom());
        customer.setAdresse(event.getAdresse());
        customer.setEmail(event.getEmail());
        customer.setTelephone(event.getTelephone());
        customerRepository.save(customer);
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {
        log.info("Handling CustomerUpdatedEvent: {}", event);
        Customer customer = customerRepository.findByCustomerId(event.getId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        customer.setNom(event.getNom());
        customer.setAdresse(event.getAdresse());
        customer.setEmail(event.getEmail());
        customer.setTelephone(event.getTelephone());
        customerRepository.save(customer);
    }

    @EventHandler
    public void on(CustomerDeletedEvent event) {
        log.info("Handling CustomerDeletedEvent: {}", event);
        Customer customer = customerRepository.findByCustomerId(event.getId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        customerRepository.delete(customer);
    }
}
