package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.PagoRequestDTO;
import com.gamestore.gamestoreApi.dtos.PagoResponseDTO;
import com.gamestore.gamestoreApi.entities.Pago;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.PagoRepository;

@Service // Lógica de negocio
public class PagoServices {
    
    private final PagoRepository pagoRepository;

    // Inyección de dependencias por constructor
    public PagoServices(PagoRepository pagoRepository){
        this.pagoRepository = pagoRepository;
    }

    // Método para crear un nuevo pago
    public PagoResponseDTO CrearPago(PagoRequestDTO pagoRequestDTO){
        // 1. Convertir el DTO de entrada a una entidad Pago.
        Pago nuevoPago = new Pago();
        nuevoPago.setMetodo(pagoRequestDTO.getMetodo());
        nuevoPago.setMonto(pagoRequestDTO.getMonto());
        nuevoPago.setFecha(pagoRequestDTO.getFecha());

        // 2. Guardamos la entidad en la base de datos.
        Pago pagoGuardado = pagoRepository.save(nuevoPago);

        // 3. Convertimos la entidad guardada en un DTO
        return convertir_A_DTO(pagoGuardado);
    }

    // Método para obtener todos los pagos
    public List<PagoResponseDTO> ObtenerTodosLosPagos(){
        // 1. Obtenemos la lista de todas las entidades Pago.
        List<Pago> pagos = pagoRepository.findAll();

        // 2. Convertimos cada entidad en su DTO correspondiente.
        return pagos.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    // Método privado para reutilizar la lógica de conversión
    private PagoResponseDTO convertir_A_DTO(Pago pago){
        PagoResponseDTO dto = new PagoResponseDTO();
        dto.setId(pago.getId());
        dto.setMetodo(pago.getMetodo());
        dto.setMonto(pago.getMonto());
        dto.setFecha(pago.getFecha());

        return dto;
    }
    // Actualizar pago
    public PagoResponseDTO ActualizarPago(Integer id, PagoRequestDTO pagoRequestDTO){
        Pago pagoExistente = pagoRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado con el ID: "+id));

        pagoExistente.setMetodo(pagoRequestDTO.getMetodo());
        pagoExistente.setMonto(pagoRequestDTO.getMonto());
        pagoExistente.setFecha(pagoRequestDTO.getFecha());

        Pago pagoActualizado = pagoRepository.save(pagoExistente);

        return convertir_A_DTO(pagoActualizado);
    }

    // Eliminar pago
    public void EliminarPago(Integer id){
        if (!pagoRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, Pago no encontrado con el ID: "+id);
        }
        pagoRepository.deleteById(id);
    }

    // Obtener pago por ID 
    public PagoResponseDTO obtenerPagoPorId(Integer id) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado con el ID: " + id));
        return convertir_A_DTO(pago);
    }
}
