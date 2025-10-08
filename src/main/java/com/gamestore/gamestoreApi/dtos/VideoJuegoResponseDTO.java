package com.gamestore.gamestoreApi.dtos;

import lombok.Data;

@Data
public class VideoJuegoResponseDTO {
    private Integer id;
    private String titulo;
    private String categoria;
    private Double valorHora;
}
