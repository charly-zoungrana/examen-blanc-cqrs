package net.zoungrana.orderservice.clients;

import net.zoungrana.orderservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface ProductClient {
    @GetMapping("/api/products/queries/{id}")
    Product findById(@PathVariable("id") String id);
}
