package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.ConsolaRequestDTO;
import com.gamestore.gamestoreApi.dtos.ConsolaResponseDTO;
import com.gamestore.gamestoreApi.entities.Consola;
import com.gamestore.gamestoreApi.entities.Sede;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.ConsolaRepository;
import com.gamestore.gamestoreApi.repositories.SedeRepository;

@Service // indica la logica del negocio
public class ConsolaServices {
    
    private final ConsolaRepository consolaRepository;
    private final SedeRepository sedeRepository;

    // Inyección de dependencias por constructor 
    public ConsolaServices(ConsolaRepository consolaRepository, SedeRepository sedeRepository){
        this.consolaRepository = consolaRepository;
        this.sedeRepository = sedeRepository;
    }

    // Crear una nueva consola
    public ConsolaResponseDTO CrearConsola(ConsolaRequestDTO consolaRequestDTO){
        Consola nuevaConsola = new Consola();
        nuevaConsola.setTipo(consolaRequestDTO.getTipo());
        nuevaConsola.setModelo(consolaRequestDTO.getModelo());
        nuevaConsola.setEstado(consolaRequestDTO.getEstado());

        // 🔹 Relación con sede
        Sede sede = sedeRepository.findById(consolaRequestDTO.getId_sede())
            .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada con el ID: " + consolaRequestDTO.getId_sede()));
        nuevaConsola.setSede(sede);

        Consola consolaGuardada = consolaRepository.save(nuevaConsola);

        return convertir_A_DTO(consolaGuardada);
    }

    // Obtener todas las consolas 
    public List<ConsolaResponseDTO> ObtenerTodasLasConsolas(){
        List<Consola> consolas = consolaRepository.findAll();
        return consolas.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    // Convertir entidad a DTO
    private ConsolaResponseDTO convertir_A_DTO(Consola consola){
        ConsolaResponseDTO dto = new ConsolaResponseDTO();
        dto.setId(consola.getId());
        dto.setTipo(consola.getTipo());
        dto.setModelo(consola.getModelo());
        dto.setEstado(consola.getEstado());

        // 🔹 Agregar nombre de la sede
        dto.setNombre_sede(consola.getSede().getNombre_sede());

        return dto;
    }   

    // Actualizar consola
    public ConsolaResponseDTO ActualizarConsola(Integer id, ConsolaRequestDTO consolaRequestDTO){
        Consola consolaExistente = consolaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Consola no encontrada con el ID: "+id));

        consolaExistente.setTipo(consolaRequestDTO.getTipo());
        consolaExistente.setModelo(consolaRequestDTO.getModelo());
        consolaExistente.setEstado(consolaRequestDTO.getEstado());

        // 🔹 Actualizar relación con sede
        Sede sede = sedeRepository.findById(consolaRequestDTO.getId_sede())
            .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada con el ID: " + consolaRequestDTO.getId_sede()));
        consolaExistente.setSede(sede);

        Consola consolaActualizada = consolaRepository.save(consolaExistente);

        return convertir_A_DTO(consolaActualizada);
    }

    // Eliminar consola
    public void EliminarConsola(Integer id){
        if (!consolaRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, Consola no encontrada con el ID: "+id);
        }
        consolaRepository.deleteById(id);
    }

    // Obtener consola por ID 
    public ConsolaResponseDTO obtenerConsolaPorId(Integer id) {
        Consola consola = consolaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Consola no encontrada con el ID: " + id));
        return convertir_A_DTO(consola);
    }
}
