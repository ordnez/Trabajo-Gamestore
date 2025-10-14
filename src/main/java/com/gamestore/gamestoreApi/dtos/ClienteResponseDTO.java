package com.gamestore.gamestoreApi.dtos;

import lombok.Data;

@Data
public class ClienteResponseDTO {
    private Integer id;
    private String nombre;
    private String apellido;
    private String documento;
    private String correo;
    private String telefono;
    private String tipoDescuentoNombre;
    private String membresiaTipo;
}
