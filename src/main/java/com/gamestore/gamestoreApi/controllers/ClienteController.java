package com.gamestore.gamestoreApi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.ClienteRequestDTO;
import com.gamestore.gamestoreApi.dtos.ClienteResponseDTO;
import com.gamestore.gamestoreApi.services.ClienteServices;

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
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteServices clienteServices;

    public ClienteController(ClienteServices clienteServices) {
        this.clienteServices = clienteServices;
    }

    // EndPoint para crear un nuevo cliente (POST)
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> CrearNuevoCliente(@Valid @RequestBody ClienteRequestDTO clienteRequestDTO) {
        ClienteResponseDTO nuevoCliente = clienteServices.CrearCliente(clienteRequestDTO);
        return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED);
    }

    // EndPoint para leer todos los clientes (GET)
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> ObtenerClientes() {
        List<ClienteResponseDTO> clientes = clienteServices.ObtenerTodosLosClientes();
        return ResponseEntity.ok(clientes);
    }

    // Mensaje de prueba
    @GetMapping("/hola")
    public String decirHola() {
        return "Hola desde CLIENTES";
    }

    // Obtener cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> ObtenerClientePorId(@PathVariable Integer id) {
        ClienteResponseDTO cliente = clienteServices.obtenerClientePorId(id);
        return ResponseEntity.ok(cliente);
    }

    // Actualizar cliente por ID
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> ActualizarCliente(@PathVariable Integer id, @Valid @RequestBody ClienteRequestDTO clienteRequestDTO) {
        ClienteResponseDTO clienteActualizado = clienteServices.ActualizarCliente(id, clienteRequestDTO);
        return ResponseEntity.ok(clienteActualizado);
    }

    // Eliminar cliente por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> EliminarCliente(@PathVariable Integer id) {
        clienteServices.EliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
