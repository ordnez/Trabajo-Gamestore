package com.gamestore.gamestoreApi.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VideoJuegoRequestDTO {
    
    @NotBlank(message = "El titulo de los video juegos no puede estar vacío.")
    private String titulo;
    
    @NotBlank(message = "La categoria de los  video juegos no puede estar vacía.")
    private String categoria;

    private Double valorHora;
}
