package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.SedeRequestDTO;
import com.gamestore.gamestoreApi.dtos.SedeResponseDTO;
import com.gamestore.gamestoreApi.entities.Sede;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.SedeRepository;

@Service //indica la logica del negocio
public class SedeServices {
    
    private final SedeRepository sedeRepository;

    // Inyeccion de dependencias por constructor 
    public SedeServices(SedeRepository sedeRepository){
        this.sedeRepository = sedeRepository;
    }

    // Crear una nueva sede
    public SedeResponseDTO CrearSede(SedeRequestDTO sedeRequestDTO){
        Sede nuevaSede = new Sede();
        nuevaSede.setNombre_sede(sedeRequestDTO.getNombre_sede());
        nuevaSede.setDireccion(sedeRequestDTO.getDireccion());
        nuevaSede.setTelefono(sedeRequestDTO.getTelefono());

        Sede sedeGuardada = sedeRepository.save(nuevaSede);

        return convertir_A_DTO(sedeGuardada);
    }

    // Obtener todas las sedes 
    public List<SedeResponseDTO> ObtenerTodasLasSedes(){
        List<Sede> sedes = sedeRepository.findAll();
        return sedes.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    // Convertir entidad a DTO
    private SedeResponseDTO convertir_A_DTO(Sede sede){
        SedeResponseDTO dto = new SedeResponseDTO();
        dto.setId(sede.getId());
        dto.setNombre_sede(sede.getNombre_sede());
        dto.setDireccion(sede.getDireccion());
        dto.setTelefono(sede.getTelefono());

        return dto;
    }   

    // Actualizar sede
    public SedeResponseDTO ActualizarSede(Integer id, SedeRequestDTO sedeRequestDTO){
        Sede sedeExistente = sedeRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada con el ID: "+id));

        sedeExistente.setNombre_sede(sedeRequestDTO.getNombre_sede());
        sedeExistente.setDireccion(sedeRequestDTO.getDireccion());
        sedeExistente.setTelefono(sedeRequestDTO.getTelefono());

        Sede sedeActualizada = sedeRepository.save(sedeExistente);

        return convertir_A_DTO(sedeActualizada);
    }

    // Eliminar sede
    public void EliminarSede(Integer id){
        if (!sedeRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, Sede no encontrada con el ID: "+id);
        }
        sedeRepository.deleteById(id);
    }

    // Obtener sede por ID (como el profe, pero corregido)
    public SedeResponseDTO obtenerSedePorId(Integer id) {
        Sede sede = sedeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada con el ID: " + id));
        return convertir_A_DTO(sede);
    }
}
