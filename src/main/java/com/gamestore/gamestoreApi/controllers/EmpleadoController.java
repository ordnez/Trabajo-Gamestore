// src/main/java/com/gamestore/gamestoreApi/controllers/EmpleadoController.java
package com.gamestore.gamestoreApi.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.EmpleadoRequestDTO;
import com.gamestore.gamestoreApi.dtos.EmpleadoResponseDTO;
import com.gamestore.gamestoreApi.services.EmpleadoServices;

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
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoServices empleadoServices;

    public EmpleadoController(EmpleadoServices empleadoServices){
        this.empleadoServices = empleadoServices;
    }

    // EndPoint para crear un nuevo empleado (POST)
    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO> CrearNuevoEmpleado(@Valid @RequestBody EmpleadoRequestDTO empleadoRequestDTO) {
        EmpleadoResponseDTO nuevoEmpleado = empleadoServices.CrearEmpleado(empleadoRequestDTO);
        return new ResponseEntity<>(nuevoEmpleado, HttpStatus.CREATED);
    }

    // EndPoint  para leer todos los empleados (GET)
    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> ObtenerEmpleados(){
        List<EmpleadoResponseDTO> empleados = empleadoServices.ObtenerTodosLosEmpleados();
        return ResponseEntity.ok(empleados);
    }
    
    @GetMapping("/hola") // ->/api/empleados/hola
    public String decirHola() {
        return "Hola desde GAMESTORE";
    }

    // Obtener empleado por ID
    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> ObtenerEmpleadoPorId(@PathVariable Integer id){
        EmpleadoResponseDTO empleado = empleadoServices.obtenerEmpleadoPorId(id);
        return ResponseEntity.ok(empleado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> ActualizarEmpleado(@PathVariable Integer id, @Valid @RequestBody EmpleadoRequestDTO empleadoRequestDTO){
        EmpleadoResponseDTO empleadoActualizado = empleadoServices.ActualizarEmpleado(id, empleadoRequestDTO);
        return ResponseEntity.ok(empleadoActualizado);
    }
    
    // eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Integer id){
        empleadoServices.EliminarEmpleado(id);

        // 1. El codigo 204 No Content es el estandar para una eliminacion exitosa
        return ResponseEntity.noContent().build();
    }
    
}
