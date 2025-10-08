package com.gamestore.gamestoreApi.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReservaRequestDTO {

    @NotNull(message = "La fecha de inicio es obligatoria.")
    private LocalDateTime fecha_inicio;

    @NotNull(message = "La fecha final es obligatoria.")
    private LocalDateTime fecha_final;

    @NotNull(message = "Las horas jugadas son obligatorias.")
    private Integer horas_jugadas;

    @NotNull(message = "El valor final es obligatorio.")
    private Float valor_final;
}
