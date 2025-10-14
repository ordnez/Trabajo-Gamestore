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

    //  Relaciones 
    @NotNull(message = "El ID del cliente es obligatorio.")
    private Integer id_cliente;

    @NotNull(message = "El ID del empleado es obligatorio.")
    private Integer id_empleado;

    @NotNull(message = "El ID del videojuego es obligatorio.")
    private Integer id_videojuego;

    @NotNull(message = "El ID de la consola es obligatorio.")
    private Integer id_consola;
}
