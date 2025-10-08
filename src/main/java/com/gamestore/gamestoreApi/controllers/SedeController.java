package com.gamestore.gamestoreApi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.SedeRequestDTO;
import com.gamestore.gamestoreApi.dtos.SedeResponseDTO;
import com.gamestore.gamestoreApi.services.SedeServices;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/sedes")
public class SedeController {

    private final SedeServices sedeServices;

    public SedeController(SedeServices sedeServices){
        this.sedeServices=sedeServices;
    }

    // EndPoint para crear una nueva sede (POST)
    @PostMapping
    public ResponseEntity<SedeResponseDTO> CrearNuevaSede(@Valid @RequestBody SedeRequestDTO sedeRequestDTO) {
        SedeResponseDTO nuevaSede = sedeServices.CrearSede(sedeRequestDTO);
        return new ResponseEntity<>(nuevaSede, HttpStatus.CREATED);
    }

    // EndPoint  para leer todas las sedes (GET)
    @GetMapping
    public ResponseEntity<List<SedeResponseDTO>> ObtenerSedes(){
        List<SedeResponseDTO> sedes = sedeServices.ObtenerTodasLasSedes();
        return ResponseEntity.ok(sedes);
    }
    
    @GetMapping("/hola") // ->/api/sedes/hola
    public String decirHola() {
        return "Hola desde GAMESTORE";
    }

     //el {id} en la url es una variable de ruta
    @GetMapping("/{id}")
    public ResponseEntity<SedeResponseDTO> ObtenerSedePorId(@PathVariable Integer id){
        // @PathVariable extrae el valor de {id} de la url
        SedeResponseDTO sede = sedeServices.obtenerSedePorId(id);
        return ResponseEntity.ok(sede);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SedeResponseDTO> ActualizarSede(@PathVariable Integer id, @Valid @RequestBody SedeRequestDTO sedeRequestDTO){
        SedeResponseDTO sedeActualizada = sedeServices.ActualizarSede(id, sedeRequestDTO);
        return ResponseEntity.ok(sedeActualizada);
    }
    
    // eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSede(@PathVariable Integer id){
        sedeServices.EliminarSede(id);

        // 1. El codigo 204 No Content es el estandar para una eliminacion exitosa
        return ResponseEntity.noContent().build();
    }
    
}