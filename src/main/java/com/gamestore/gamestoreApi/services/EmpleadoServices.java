package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.EmpleadoRequestDTO;
import com.gamestore.gamestoreApi.dtos.EmpleadoResponseDTO;
import com.gamestore.gamestoreApi.entities.Empleado;
import com.gamestore.gamestoreApi.entities.Sede;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.EmpleadoRepository;
import com.gamestore.gamestoreApi.repositories.SedeRepository;

@Service
public class EmpleadoServices {

    private final EmpleadoRepository empleadoRepository;
    private final SedeRepository sedeRepository;

    public EmpleadoServices(EmpleadoRepository empleadoRepository, SedeRepository sedeRepository) {
        this.empleadoRepository = empleadoRepository;
        this.sedeRepository = sedeRepository;
    }

    // Crear nuevo empleado
    public EmpleadoResponseDTO CrearEmpleado(EmpleadoRequestDTO empleadoRequestDTO) {
        Sede sede = sedeRepository.findById(empleadoRequestDTO.getId_sede())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sede no encontrada con el ID: " + empleadoRequestDTO.getId_sede()));

        Empleado nuevo = new Empleado();
        nuevo.setNombre(empleadoRequestDTO.getNombre());
        nuevo.setCargo(empleadoRequestDTO.getCargo());
        nuevo.setSede(sede);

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

    // Convertir entidad a DTO
    private EmpleadoResponseDTO convertir_A_DTO(Empleado empleado) {
        EmpleadoResponseDTO dto = new EmpleadoResponseDTO();
        dto.setId(empleado.getId());
        dto.setNombre(empleado.getNombre());
        dto.setCargo(empleado.getCargo());
        dto.setSedeNombre(empleado.getSede().getNombre_sede());
        return dto;
    }

    // Actualizar empleado
    public EmpleadoResponseDTO ActualizarEmpleado(Integer id, EmpleadoRequestDTO empleadoRequestDTO) {
        Empleado empleadoExistente = empleadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con el ID: " + id));

        Sede sede = sedeRepository.findById(empleadoRequestDTO.getId_sede())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sede no encontrada con el ID: " + empleadoRequestDTO.getId_sede()));

        empleadoExistente.setNombre(empleadoRequestDTO.getNombre());
        empleadoExistente.setCargo(empleadoRequestDTO.getCargo());
        empleadoExistente.setSede(sede);

        Empleado empleadoActualizado = empleadoRepository.save(empleadoExistente);
        return convertir_A_DTO(empleadoActualizado);
    }

    // Eliminar empleado
    public void EliminarEmpleado(Integer id) {
        if (!empleadoRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar, Empleado no encontrado con el ID: " + id);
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
