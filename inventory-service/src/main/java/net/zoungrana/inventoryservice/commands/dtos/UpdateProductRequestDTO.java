package net.zoungrana.inventoryservice.commands.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.zoungrana.inventoryservice.enums.ProductState;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProductRequestDTO {
    private String id;
    private String nom;
    private double prix;
    private int quantiteStock;
    private ProductState etat;
    private String categoryId;
}
