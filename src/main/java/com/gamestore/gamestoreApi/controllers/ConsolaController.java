package com.gamestore.gamestoreApi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.ConsolaRequestDTO;
import com.gamestore.gamestoreApi.dtos.ConsolaResponseDTO;
import com.gamestore.gamestoreApi.services.ConsolaServices;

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
@RequestMapping("/api/consolas")
public class ConsolaController {

    private final ConsolaServices consolaServices;

    public ConsolaController(ConsolaServices consolaServices){
        this.consolaServices = consolaServices;
    }

    // EndPoint para crear una nueva consola (POST)
    @PostMapping
    public ResponseEntity<ConsolaResponseDTO> CrearNuevaConsola(@Valid @RequestBody ConsolaRequestDTO consolaRequestDTO) {
        ConsolaResponseDTO nuevaConsola = consolaServices.CrearConsola(consolaRequestDTO);
        return new ResponseEntity<>(nuevaConsola, HttpStatus.CREATED);
    }

    // EndPoint para leer todas las consolas (GET)
    @GetMapping
    public ResponseEntity<List<ConsolaResponseDTO>> ObtenerConsolas(){
        List<ConsolaResponseDTO> consolas = consolaServices.ObtenerTodasLasConsolas();
        return ResponseEntity.ok(consolas);
    }
    
    @GetMapping("/hola") // -> /api/consolas/hola
    public String decirHola() {
        return "Hola desde GAMESTORE";
    }

    // Obtener consola por ID
    @GetMapping("/{id}")
    public ResponseEntity<ConsolaResponseDTO> ObtenerConsolaPorId(@PathVariable Integer id){
        ConsolaResponseDTO consola = consolaServices.obtenerConsolaPorId(id);
        return ResponseEntity.ok(consola);
    }

    // Actualizar consola por ID
    @PutMapping("/{id}")
    public ResponseEntity<ConsolaResponseDTO> ActualizarConsola(@PathVariable Integer id, @Valid @RequestBody ConsolaRequestDTO consolaRequestDTO){
        ConsolaResponseDTO consolaActualizada = consolaServices.ActualizarConsola(id, consolaRequestDTO);
        return ResponseEntity.ok(consolaActualizada);
    }
    
    // eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarConsola(@PathVariable Integer id){
        consolaServices.EliminarConsola(id);
        return ResponseEntity.noContent().build();
    }
}
