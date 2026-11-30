package net.zoungrana.orderservice.commands.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOrderRequestDTO {
    private String id;
    private LocalDate dateLivraison;
    private String adresseLivraison;
}
