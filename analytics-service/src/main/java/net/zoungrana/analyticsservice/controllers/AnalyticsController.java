package net.zoungrana.analyticsservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.zoungrana.analyticsservice.entities.OrderAnalytics;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@Tag(name = "Analytics", description = "API pour les analytics de commandes")
public class AnalyticsController {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final List<OrderAnalytics> analyticsList = new ArrayList<>();

    @GetMapping("/orders")
    @Operation(summary = "Récupérer les analytics de commandes", description = "Retourne les analytics de commandes sur une fenêtre de 5 secondes")
    public ResponseEntity<List<OrderAnalytics>> getOrderAnalytics() {
        return ResponseEntity.ok(analyticsList);
    }

    @GetMapping("/orders/current")
    @Operation(summary = "Récupérer les analytics courants", description = "Retourne les analytics courants")
    public ResponseEntity<OrderAnalytics> getCurrentAnalytics() {
        if (analyticsList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(analyticsList.get(analyticsList.size() - 1));
    }
}
