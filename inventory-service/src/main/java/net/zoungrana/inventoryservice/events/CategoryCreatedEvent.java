package net.zoungrana.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryCreatedEvent {
    private String id;
    private String nom;
    private String description;
}
