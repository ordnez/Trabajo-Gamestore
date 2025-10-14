package com.gamestore.gamestoreApi.dtos;


import lombok.Data;

@Data
public class EmpleadoResponseDTO {
  
    private Integer id;
    private String nombre;
    private String cargo;
    private String sedeNombre;
    
}
