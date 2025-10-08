package com.gamestore.gamestoreApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MembresiaRequestDTO {

    @NotBlank(message = "El tipo de la membresía no puede estar vacío.")
    private String tipo;

    @NotNull(message = "El descuento no puede ser nulo.")
    private Double descuento;
}
