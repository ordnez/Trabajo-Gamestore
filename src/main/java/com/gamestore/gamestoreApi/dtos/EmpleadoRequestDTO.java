package com.gamestore.gamestoreApi.dtos;



import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmpleadoRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío.")
    private String nombre;

    @NotBlank(message = "El cargo no puede estar vacío.")
    private String cargo;

    
}
