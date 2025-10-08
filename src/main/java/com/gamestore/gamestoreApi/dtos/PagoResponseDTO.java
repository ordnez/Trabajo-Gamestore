package com.gamestore.gamestoreApi.dtos;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class PagoResponseDTO {
    private Integer id;
    private String metodo;
    private Double monto;
    private LocalDateTime fecha;
}
