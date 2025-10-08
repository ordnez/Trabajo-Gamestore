package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.VideoJuegoRequestDTO;
import com.gamestore.gamestoreApi.dtos.VideoJuegoResponseDTO;
import com.gamestore.gamestoreApi.entities.VideoJuego;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.VideoJuegoRepository;

@Service
public class VideoJuegoServices {
    
    private final VideoJuegoRepository videoJuegoRepository;

    public VideoJuegoServices(VideoJuegoRepository videoJuegoRepository) {
        this.videoJuegoRepository = videoJuegoRepository;
    }

    // Crear videojuego
    public VideoJuegoResponseDTO CrearVideoJuego(VideoJuegoRequestDTO dto) {
        VideoJuego nuevo = new VideoJuego();
        nuevo.setTitulo(dto.getTitulo());
        nuevo.setCategoria(dto.getCategoria());
        nuevo.setValorHora(dto.getValorHora());

        VideoJuego guardado = videoJuegoRepository.save(nuevo);
        return convertir_A_DTO(guardado);
    }

    // Listar todos
    public List<VideoJuegoResponseDTO> ObtenerTodosLosVideoJuego() {
        return videoJuegoRepository.findAll()
                .stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    // Obtener por ID
    public VideoJuegoResponseDTO obtenerVideoJuegoPorId(Integer id) {
        VideoJuego v = videoJuegoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("VideoJuego no encontrado con ID: " + id));
        return convertir_A_DTO(v);
    }

    // Actualizar
    public VideoJuegoResponseDTO ActualizarVideoJuego(Integer id, VideoJuegoRequestDTO dto) {
        VideoJuego existente = videoJuegoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("VideoJuego no encontrado con ID: " + id));

        existente.setTitulo(dto.getTitulo());
        existente.setCategoria(dto.getCategoria());
        existente.setValorHora(dto.getValorHora());

        VideoJuego actualizado = videoJuegoRepository.save(existente);
        return convertir_A_DTO(actualizado);
    }

    // Eliminar
    public void EliminarVideoJuego(Integer id) {
        if (!videoJuegoRepository.existsById(id)) {
            throw new ResourceNotFoundException("VideoJuego no encontrado con ID: " + id);
        }
        videoJuegoRepository.deleteById(id);
    }

    // Convertir entidad a DTO
    private VideoJuegoResponseDTO convertir_A_DTO(VideoJuego v) {
        VideoJuegoResponseDTO dto = new VideoJuegoResponseDTO();
        dto.setId(v.getId());
        dto.setTitulo(v.getTitulo());
        dto.setCategoria(v.getCategoria());
        dto.setValorHora(v.getValorHora());
        return dto;
    }

    public void CrearVideoJuego(Integer id) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'CrearVideoJuego'");
    }
}
