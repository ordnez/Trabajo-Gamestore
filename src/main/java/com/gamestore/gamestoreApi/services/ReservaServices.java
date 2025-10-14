package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.ReservaRequestDTO;
import com.gamestore.gamestoreApi.dtos.ReservaResponseDTO;
import com.gamestore.gamestoreApi.entities.Cliente;
import com.gamestore.gamestoreApi.entities.Consola;
import com.gamestore.gamestoreApi.entities.Empleado;
import com.gamestore.gamestoreApi.entities.Reserva;
import com.gamestore.gamestoreApi.entities.VideoJuego;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.ClienteRepository;
import com.gamestore.gamestoreApi.repositories.ConsolaRepository;
import com.gamestore.gamestoreApi.repositories.EmpleadoRepository;
import com.gamestore.gamestoreApi.repositories.ReservaRepository;
import com.gamestore.gamestoreApi.repositories.VideoJuegoRepository;

@Service
public class ReservaServices {

    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final EmpleadoRepository empleadoRepository;
    private final VideoJuegoRepository videojuegoRepository;
    private final ConsolaRepository consolaRepository;

    public ReservaServices(
            ReservaRepository reservaRepository,
            ClienteRepository clienteRepository,
            EmpleadoRepository empleadoRepository,
            VideoJuegoRepository videojuegoRepository,
            ConsolaRepository consolaRepository) {
        this.reservaRepository = reservaRepository;
        this.clienteRepository = clienteRepository;
        this.empleadoRepository = empleadoRepository;
        this.videojuegoRepository = videojuegoRepository;
        this.consolaRepository = consolaRepository;
    }

    // Crear nueva reserva
    public ReservaResponseDTO CrearReserva(ReservaRequestDTO dto) {
        Reserva nueva = new Reserva();
        nueva.setFecha_inicio(dto.getFecha_inicio());
        nueva.setFecha_final(dto.getFecha_final());
        nueva.setHoras_jugadas(dto.getHoras_jugadas());
        nueva.setValor_final(dto.getValor_final());

        // 🔹 Relaciones
        Cliente cliente = clienteRepository.findById(dto.getId_cliente())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Cliente no encontrado con ID: " + dto.getId_cliente()));
        Empleado empleado = empleadoRepository.findById(dto.getId_empleado())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Empleado no encontrado con ID: " + dto.getId_empleado()));
        VideoJuego videojuego = videojuegoRepository.findById(dto.getId_videojuego())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Videojuego no encontrado con ID: " + dto.getId_videojuego()));
        Consola consola = consolaRepository.findById(dto.getId_consola())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Consola no encontrada con ID: " + dto.getId_consola()));

        nueva.setCliente(cliente);
        nueva.setEmpleado(empleado);
        nueva.setVideojuego(videojuego);
        nueva.setConsola(consola);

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

        // 🔹 Agregar nombres de las relaciones

        dto.setNombre_cliente(reserva.getCliente().getNombre());
        dto.setNombre_empleado(reserva.getEmpleado().getNombre());
        dto.setTitulo_videojuego(reserva.getVideojuego().getTitulo());
        dto.setNombre_consola(reserva.getConsola().getTipo());

        return dto;
    }

    // Actualizar reserva
    public ReservaResponseDTO ActualizarReserva(Integer id, ReservaRequestDTO dto) {
        Reserva existente = reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con el ID: " + id));

        // Actualizar campos básicos
        existente.setFecha_inicio(dto.getFecha_inicio());
        existente.setFecha_final(dto.getFecha_final());
        existente.setHoras_jugadas(dto.getHoras_jugadas());
        existente.setValor_final(dto.getValor_final());
    

    // Actualizar relaciones
    existente.setCliente(clienteRepository.findById(dto.getId_cliente())
            .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + dto.getId_cliente())));
    existente.setEmpleado(empleadoRepository.findById(dto.getId_empleado())
            .orElseThrow(
                    () -> new ResourceNotFoundException("Empleado no encontrado con ID: " + dto.getId_empleado())));
    existente.setVideojuego(videojuegoRepository.findById(dto.getId_videojuego())
            .orElseThrow(
                    () -> new ResourceNotFoundException("Videojuego no encontrado con ID: " + dto.getId_videojuego())));
    existente.setConsola(consolaRepository.findById(dto.getId_consola())
            .orElseThrow(() -> new ResourceNotFoundException("Consola no encontrada con ID: " + dto.getId_consola())));

    // Guardar cambios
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
