package com.gamestore.gamestoreApi.dtos;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmpleadoRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío.")
    private String nombre;

    @NotBlank(message = "El cargo no puede estar vacío.")
    private String cargo;

    @NotNull(message = "el ID del tipo sede es obligatorio.")
    private Integer id_sede;
    
}
