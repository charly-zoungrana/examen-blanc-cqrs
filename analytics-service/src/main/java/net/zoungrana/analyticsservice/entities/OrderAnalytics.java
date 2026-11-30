package net.zoungrana.analyticsservice.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderAnalytics {
    private Instant windowStart;
    private Instant windowEnd;
    private long nbCommandes;
    private double totalCommandes;
}
