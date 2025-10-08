package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.ReservaRequestDTO;
import com.gamestore.gamestoreApi.dtos.ReservaResponseDTO;
import com.gamestore.gamestoreApi.entities.Reserva;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.ReservaRepository;

@Service
public class ReservaServices {

    private final ReservaRepository reservaRepository;

    public ReservaServices(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    // Crear nueva reserva
    public ReservaResponseDTO CrearReserva(ReservaRequestDTO dto) {
        Reserva nueva = new Reserva();
        nueva.setFecha_inicio(dto.getFecha_inicio());
        nueva.setFecha_final(dto.getFecha_final());
        nueva.setHoras_jugadas(dto.getHoras_jugadas());
        nueva.setValor_final(dto.getValor_final());

        Reserva guardada = reservaRepository.save(nueva);
        return convertir_A_DTO(guardada);
    }

    // Listar todas las reservas
    public List<ReservaResponseDTO> ObtenerTodasLasReservas() {
        return reservaRepository.findAll()
                .stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    private ReservaResponseDTO convertir_A_DTO(Reserva reserva) {
        ReservaResponseDTO dto = new ReservaResponseDTO();
        dto.setId(reserva.getId());
        dto.setFecha_inicio(reserva.getFecha_inicio());
        dto.setFecha_final(reserva.getFecha_final());
        dto.setHoras_jugadas(reserva.getHoras_jugadas());
        dto.setValor_final(reserva.getValor_final());
        return dto;
    }
    // Actualizar reserva
    public ReservaResponseDTO ActualizarReserva(Integer id, ReservaRequestDTO reservaRequestDTO){
        Reserva existente = reservaRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con el ID: "+id));

        existente.setFecha_inicio(reservaRequestDTO.getFecha_inicio());
        existente.setFecha_final(reservaRequestDTO.getFecha_final());
        existente.setHoras_jugadas(reservaRequestDTO.getHoras_jugadas());
        existente.setValor_final(reservaRequestDTO.getValor_final());

        Reserva actualizada = reservaRepository.save(existente);

        return convertir_A_DTO(actualizada);
    }

    // Eliminar reserva
    public void EliminarReserva(Integer id){
        if (!reservaRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, Reserva no encontrada con el ID: "+id);
        }
        reservaRepository.deleteById(id);
    }

    // Obtener reserva por ID 
    public ReservaResponseDTO obtenerReservaPorId(Integer id) {
        Reserva r = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con el ID: " + id));
        return convertir_A_DTO(r);
    }
}
