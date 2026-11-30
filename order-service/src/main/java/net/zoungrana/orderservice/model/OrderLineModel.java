package net.zoungrana.orderservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** A persisted order line combined with its non-persisted product representation. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderLineModel {
    private String orderLineId;
    private int quantite;
    private double prixUnitaire;
    private double remise;
    private Product product;
}
