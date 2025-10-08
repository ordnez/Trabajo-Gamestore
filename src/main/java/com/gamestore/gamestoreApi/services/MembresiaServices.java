package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.MembresiaRequestDTO;
import com.gamestore.gamestoreApi.dtos.MembresiaResponseDTO;
import com.gamestore.gamestoreApi.entities.Membresia;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.MembresiaRepository;

@Service
public class MembresiaServices {
    
    private final MembresiaRepository membresiaRepository;

    public MembresiaServices(MembresiaRepository membresiaRepository){
        this.membresiaRepository = membresiaRepository;
    }

    // Crear nueva membresía
    public MembresiaResponseDTO CrearMembresia(MembresiaRequestDTO membresiaRequestDTO){
        Membresia nueva = new Membresia();
        nueva.setTipo(membresiaRequestDTO.getTipo());
        nueva.setDescuento(membresiaRequestDTO.getDescuento());

        Membresia guardada = membresiaRepository.save(nueva);
        return convertir_A_DTO(guardada);
    }

    // Obtener todas las membresías
    public List<MembresiaResponseDTO> ObtenerTodasLasMembresias(){
        List<Membresia> lista = membresiaRepository.findAll();
        return lista.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    private MembresiaResponseDTO convertir_A_DTO(Membresia membresia){
        MembresiaResponseDTO dto = new MembresiaResponseDTO();
        dto.setId(membresia.getId());
        dto.setTipo(membresia.getTipo());
        dto.setDescuento(membresia.getDescuento());
        return dto;
    }
    // Actualizar membresia
    public MembresiaResponseDTO ActualizarMembresia(Integer id, MembresiaRequestDTO membresiaRequestDTO){
        Membresia existente = membresiaRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Membresia no encontrada con el ID: "+id));

        existente.setTipo(membresiaRequestDTO.getTipo());
        existente.setDescuento(membresiaRequestDTO.getDescuento());

        Membresia actualizada = membresiaRepository.save(existente);

        return convertir_A_DTO(actualizada);
    }

    // Eliminar membresia
    public void EliminarMembresia(Integer id){
        if (!membresiaRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, Membresia no encontrada con el ID: "+id);
        }
        membresiaRepository.deleteById(id);
    }

    // Obtener membresia por ID 
    public MembresiaResponseDTO obtenerMembresiaPorId(Integer id) {
        Membresia m = membresiaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membresia no encontrada con el ID: " + id));
        return convertir_A_DTO(m);
    }
}
