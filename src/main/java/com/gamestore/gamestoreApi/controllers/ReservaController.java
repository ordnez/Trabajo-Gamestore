package com.gamestore.gamestoreApi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.ReservaRequestDTO;
import com.gamestore.gamestoreApi.dtos.ReservaResponseDTO;
import com.gamestore.gamestoreApi.services.ReservaServices;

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
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaServices reservaServices;

    public ReservaController(ReservaServices reservaServices) {
        this.reservaServices = reservaServices;
    }

    // Crear nueva reserva
    @PostMapping
    public ResponseEntity<ReservaResponseDTO> CrearNuevaReserva(@Valid @RequestBody ReservaRequestDTO dto) {
        ReservaResponseDTO nueva = reservaServices.CrearReserva(dto);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    // Listar todas las reservas
    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> ObtenerReservas() {
        List<ReservaResponseDTO> lista = reservaServices.ObtenerTodasLasReservas();
        return ResponseEntity.ok(lista);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> ObtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(reservaServices.obtenerReservaPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> Actualizar(@PathVariable Integer id, @RequestBody ReservaRequestDTO dto) {
        return ResponseEntity.ok(reservaServices.ActualizarReserva(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> Eliminar(@PathVariable Integer id) {
        reservaServices.EliminarReserva(id);
        return ResponseEntity.noContent().build();
    }
}
