package com.gamestore.gamestoreApi.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío.")
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío.")
    private String apellido;

    @NotBlank(message = "El documento no puede estar vacío.")
    private String documento;

    @Email(message = "El correo debe tener un formato válido.")
    private String correo;

    @NotBlank(message = "El teléfono no puede estar vacío.")
    private String telefono;

    @NotNull(message = "el ID del tipo de descuento es obligatorio.")
    private Integer id_tipo_descuento;

    @NotNull(message = "el ID del tipo de membresia es obligatorio.")
    private Integer id_membresia;
}
