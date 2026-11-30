package net.zoungrana.inventoryservice.query.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.zoungrana.inventoryservice.enums.ProductState;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String productId;
    
    private String nom;
    private double prix;
    private int quantiteStock;
    
    @Enumerated(EnumType.STRING)
    private ProductState etat;
    
    private String categoryId;
}
