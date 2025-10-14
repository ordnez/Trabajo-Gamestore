package com.gamestore.gamestoreApi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Consola {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String tipo;
    private String modelo;
    private String estado;

    // relación con sede
    @ManyToOne
    @JoinColumn(name = "id_sede", nullable = false)
    private Sede sede;
}
