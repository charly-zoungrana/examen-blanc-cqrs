package net.zoungrana.customerservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerCreatedEvent {
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}
