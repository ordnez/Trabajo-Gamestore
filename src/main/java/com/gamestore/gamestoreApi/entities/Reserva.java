package com.gamestore.gamestoreApi.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime fecha_inicio;
    private LocalDateTime fecha_final;
    private Integer horas_jugadas;
    private Float valor_final;

    // Relación con Cliente
    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    // Relación con Empleado (quien registró/atendió la reserva)
    @ManyToOne
    @JoinColumn(name = "id_empleado", nullable = false)
    private Empleado empleado;

    // Relación con Videojuego reservado
    @ManyToOne
    @JoinColumn(name = "id_videojuego", nullable = false)
    private VideoJuego videojuego;

    // Relación con Consola asignada para la reserva
    @ManyToOne
    @JoinColumn(name = "id_consola", nullable = false)
    private Consola consola;
    
}

