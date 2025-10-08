package com.gamestore.gamestoreApi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.VideoJuegoRequestDTO;
import com.gamestore.gamestoreApi.dtos.VideoJuegoResponseDTO;
import com.gamestore.gamestoreApi.services.VideoJuegoServices;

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
@RequestMapping("/api/videojuegos")
public class VideoJuegoController {

    private final VideoJuegoServices videojuegoServices;

    public VideoJuegoController(VideoJuegoServices videojuegoServices){
        this.videojuegoServices = videojuegoServices;
    }

    // Crear videojuego
    @PostMapping
    public ResponseEntity<VideoJuegoResponseDTO> CrearNuevoVideojuego(@Valid @RequestBody VideoJuegoRequestDTO videojuegoRequestDTO) {
        VideoJuegoResponseDTO nuevoVideoJuego = videojuegoServices.CrearVideoJuego(videojuegoRequestDTO);
        return new ResponseEntity<>(nuevoVideoJuego, HttpStatus.CREATED);
    }

    // Listar todos los videojuegos
    @GetMapping
    public ResponseEntity<List<VideoJuegoResponseDTO>> ObtenerVideoJuegos(){
        List<VideoJuegoResponseDTO> videojuegos = videojuegoServices.ObtenerTodosLosVideoJuego();
        return ResponseEntity.ok(videojuegos);
    }
    
    @GetMapping("/hola")
    public String decirHola() {
        return "Hola desde GAMESTORE";
    }

    // Obtener videojuego por ID
    @GetMapping("/{id}")
    public ResponseEntity<VideoJuegoResponseDTO> ObtenerVideoJuegoPorId(@PathVariable Integer id){
        VideoJuegoResponseDTO videojuego = videojuegoServices.obtenerVideoJuegoPorId(id);
        return ResponseEntity.ok(videojuego);
    }

    // Actualizar videojuego por ID
    @PutMapping("/{id}")
    public ResponseEntity<VideoJuegoResponseDTO> ActualizarVideoJuego(@PathVariable Integer id, @Valid @RequestBody VideoJuegoRequestDTO videojuegoRequestDTO){
        VideoJuegoResponseDTO videojuegoActualizado = videojuegoServices.ActualizarVideoJuego(id, videojuegoRequestDTO);
        return ResponseEntity.ok(videojuegoActualizado);
    }

    // Eliminar videojuego por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> EliminarVideoJuego(@PathVariable Integer id){
        videojuegoServices.CrearVideoJuego(id);
        return ResponseEntity.noContent().build();
    }
}
