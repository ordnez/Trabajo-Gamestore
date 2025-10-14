package com.gamestore.gamestoreApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ConsolaRequestDTO {

    @NotBlank(message = "El tipo no puede estar vacío.")
    private String tipo;

    @NotBlank(message = "El modelo no puede estar vacío.")
    private String modelo;

    @NotBlank(message = "El estado no puede estar vacío.")
    private String estado;

    @NotNull(message = "El ID de la sede es obligatorio.")
    private Integer id_sede;
}
