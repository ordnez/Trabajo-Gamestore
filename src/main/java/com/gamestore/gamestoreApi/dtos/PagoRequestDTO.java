package com.gamestore.gamestoreApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class PagoRequestDTO {

    @NotBlank(message = "El método de pago no puede estar vacío.")
    private String metodo;

    @NotNull(message = "El monto no puede ser nulo.")
    private Double monto;

    @NotNull(message = "La fecha no puede ser nula.")
    private LocalDateTime fecha;
}
