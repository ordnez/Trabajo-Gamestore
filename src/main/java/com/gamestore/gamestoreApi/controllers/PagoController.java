package com.gamestore.gamestoreApi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.PagoRequestDTO;
import com.gamestore.gamestoreApi.dtos.PagoResponseDTO;
import com.gamestore.gamestoreApi.services.PagoServices;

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
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoServices pagoServices;

    public PagoController(PagoServices pagoServices){
        this.pagoServices = pagoServices;
    }

    // EndPoint para crear un nuevo pago (POST)
    @PostMapping
    public ResponseEntity<PagoResponseDTO> CrearNuevoPago(@Valid @RequestBody PagoRequestDTO pagoRequestDTO) {
        PagoResponseDTO nuevoPago = pagoServices.CrearPago(pagoRequestDTO);
        return new ResponseEntity<>(nuevoPago, HttpStatus.CREATED);
    }

    // EndPoint para leer todos los pagos (GET)
    @GetMapping
    public ResponseEntity<List<PagoResponseDTO>> ObtenerPagos(){
        List<PagoResponseDTO> pagos = pagoServices.ObtenerTodosLosPagos();
        return ResponseEntity.ok(pagos);
    }

    @GetMapping("/ping") // -> /api/pagos/ping
    public String testPing() {
        return "Ping desde GAMESTORE - Pagos funcionando ✅";
    }
    @GetMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> ObtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(pagoServices.obtenerPagoPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> Actualizar(@PathVariable Integer id, @RequestBody PagoRequestDTO dto) {
        return ResponseEntity.ok(pagoServices.ActualizarPago(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> Eliminar(@PathVariable Integer id) {
        pagoServices.EliminarPago(id);
        return ResponseEntity.noContent().build();
    }
}
