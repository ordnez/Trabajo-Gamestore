package com.gamestore.gamestoreApi.dtos;

import lombok.Data;

@Data
public class ConsolaResponseDTO {
    private Integer id;
    private String tipo;
    private String modelo;
    private String estado;
}
