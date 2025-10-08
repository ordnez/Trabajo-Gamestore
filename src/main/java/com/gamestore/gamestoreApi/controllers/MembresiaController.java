package com.gamestore.gamestoreApi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.MembresiaRequestDTO;
import com.gamestore.gamestoreApi.dtos.MembresiaResponseDTO;
import com.gamestore.gamestoreApi.services.MembresiaServices;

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
@RequestMapping("/api/membresias")
public class MembresiaController {

    private final MembresiaServices membresiaServices;

    public MembresiaController(MembresiaServices membresiaServices){
        this.membresiaServices = membresiaServices;
    }

    // Crear nueva membresía
    @PostMapping
    public ResponseEntity<MembresiaResponseDTO> CrearNuevaMembresia(@Valid @RequestBody MembresiaRequestDTO dto) {
        MembresiaResponseDTO nueva = membresiaServices.CrearMembresia(dto);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    // Listar todas las membresías
    @GetMapping
    public ResponseEntity<List<MembresiaResponseDTO>> ObtenerMembresias(){
        List<MembresiaResponseDTO> lista = membresiaServices.ObtenerTodasLasMembresias();
        return ResponseEntity.ok(lista);
    }
    @GetMapping("/{id}")
    public ResponseEntity<MembresiaResponseDTO> ObtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(membresiaServices.obtenerMembresiaPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembresiaResponseDTO> Actualizar(@PathVariable Integer id, @RequestBody MembresiaRequestDTO dto) {
        return ResponseEntity.ok(membresiaServices.ActualizarMembresia(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> Eliminar(@PathVariable Integer id) {
        membresiaServices.EliminarMembresia(id);
        return ResponseEntity.noContent().build();
    }
}
