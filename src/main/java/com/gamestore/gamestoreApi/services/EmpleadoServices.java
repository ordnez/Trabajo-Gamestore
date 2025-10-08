package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.EmpleadoRequestDTO;
import com.gamestore.gamestoreApi.dtos.EmpleadoResponseDTO;
import com.gamestore.gamestoreApi.entities.Empleado;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.EmpleadoRepository;

@Service
public class EmpleadoServices {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoServices(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    // Crear nuevo empleado
    public EmpleadoResponseDTO CrearEmpleado(EmpleadoRequestDTO dto) {
        Empleado nuevo = new Empleado();
        nuevo.setNombre(dto.getNombre());
        nuevo.setCargo(dto.getCargo());
        

        Empleado guardado = empleadoRepository.save(nuevo);
        return convertir_A_DTO(guardado);
    }

    // Listar todos los empleados
    public List<EmpleadoResponseDTO> ObtenerTodosLosEmpleados() {
        return empleadoRepository.findAll()
                .stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    private EmpleadoResponseDTO convertir_A_DTO(Empleado empleado) {
        EmpleadoResponseDTO dto = new EmpleadoResponseDTO();
        dto.setId(empleado.getId());
        dto.setNombre(empleado.getNombre());
        dto.setCargo(empleado.getCargo());
        
        return dto;
    }
    // Actualizar empleado
    public EmpleadoResponseDTO ActualizarEmpleado(Integer id, EmpleadoRequestDTO empleadoRequestDTO){
        Empleado empleadoExistente = empleadoRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con el ID: "+id));

        empleadoExistente.setNombre(empleadoRequestDTO.getNombre());
        empleadoExistente.setCargo(empleadoRequestDTO.getCargo());
        
        

        Empleado empleadoActualizado = empleadoRepository.save(empleadoExistente);

        return convertir_A_DTO(empleadoActualizado);
    }

    // Eliminar empleado
    public void EliminarEmpleado(Integer id){
        if (!empleadoRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, Empleado no encontrado con el ID: "+id);
        }
        empleadoRepository.deleteById(id);
    }

    // Obtener empleado por ID 
    public EmpleadoResponseDTO obtenerEmpleadoPorId(Integer id) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con el ID: " + id));
        return convertir_A_DTO(empleado);
    }
}