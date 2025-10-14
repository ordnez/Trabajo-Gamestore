package com.gamestore.gamestoreApi.dtos;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ReservaResponseDTO {
    private Integer id;
    private LocalDateTime fecha_inicio;
    private LocalDateTime fecha_final;
    private Integer horas_jugadas;
    private Float valor_final;

    // Relaciones
    private String nombre_cliente;
    private String nombre_empleado;
    private String titulo_videojuego;
    private String nombre_consola;
}
