package net.zoungrana.orderservice.clients;

import net.zoungrana.orderservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerClient {
    @GetMapping("/api/customers/queries/{id}")
    Customer findById(@PathVariable("id") String id);
}
