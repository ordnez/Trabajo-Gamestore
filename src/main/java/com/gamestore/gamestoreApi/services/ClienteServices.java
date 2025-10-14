package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.ClienteRequestDTO;
import com.gamestore.gamestoreApi.dtos.ClienteResponseDTO;
import com.gamestore.gamestoreApi.entities.Cliente;
import com.gamestore.gamestoreApi.entities.TipoDescuento;
import com.gamestore.gamestoreApi.entities.Membresia;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.ClienteRepository;
import com.gamestore.gamestoreApi.repositories.TipoDescuentoRepository;
import com.gamestore.gamestoreApi.repositories.MembresiaRepository;

@Service // Indica la lógica del negocio
public class ClienteServices {

    private final ClienteRepository clienteRepository;
    private final TipoDescuentoRepository tipoDescuentoRepository;
    private final MembresiaRepository membresiaRepository;

    // Inyección de dependencias por constructor
    public ClienteServices(ClienteRepository clienteRepository,
            TipoDescuentoRepository tipoDescuentoRepository,
            MembresiaRepository membresiaRepository) {
        this.clienteRepository = clienteRepository;
        this.tipoDescuentoRepository = tipoDescuentoRepository;
        this.membresiaRepository = membresiaRepository;
    }

    // Crear un nuevo cliente
    public ClienteResponseDTO CrearCliente(ClienteRequestDTO clienteRequestDTO) {
        TipoDescuento tipoDescuento = tipoDescuentoRepository.findById(clienteRequestDTO.getId_tipo_descuento())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tipo de descuento no encontrado con el ID: " + clienteRequestDTO.getId_tipo_descuento()));

        Membresia membresia = membresiaRepository.findById(clienteRequestDTO.getId_membresia())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Membresía no encontrada con el ID: " + clienteRequestDTO.getId_membresia()));

        Cliente nuevoCliente = new Cliente();
        nuevoCliente.setNombre(clienteRequestDTO.getNombre());
        nuevoCliente.setApellido(clienteRequestDTO.getApellido());
        nuevoCliente.setDocumento(clienteRequestDTO.getDocumento());
        nuevoCliente.setCorreo(clienteRequestDTO.getCorreo());
        nuevoCliente.setTelefono(clienteRequestDTO.getTelefono());
        // Relaciones
        nuevoCliente.setTipoDescuento(tipoDescuento);
        nuevoCliente.setMembresia(membresia);

        Cliente clienteGuardado = clienteRepository.save(nuevoCliente);

        return convertir_A_DTO(clienteGuardado);
    }

    // Obtener todos los clientes
    public List<ClienteResponseDTO> ObtenerTodosLosClientes() {
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    // Convertir entidad a DTO
    private ClienteResponseDTO convertir_A_DTO(Cliente cliente) {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setApellido(cliente.getApellido());
        dto.setDocumento(cliente.getDocumento());
        dto.setCorreo(cliente.getCorreo());
        dto.setTelefono(cliente.getTelefono());
        // Relaciones
        dto.setTipoDescuentoNombre(cliente.getTipoDescuento().getNombre_descuento());
        dto.setMembresiaTipo(cliente.getMembresia().getTipo());
        return dto;
    }

    // Actualizar cliente
    public ClienteResponseDTO ActualizarCliente(Integer id, ClienteRequestDTO clienteRequestDTO) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con el ID: " + id));

        TipoDescuento tipoDescuento = tipoDescuentoRepository.findById(clienteRequestDTO.getId_tipo_descuento())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tipo de descuento no encontrado con el ID: " + clienteRequestDTO.getId_tipo_descuento()));

        Membresia membresia = membresiaRepository.findById(clienteRequestDTO.getId_membresia())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Membresía no encontrada con el ID: " + clienteRequestDTO.getId_membresia()));

        clienteExistente.setNombre(clienteRequestDTO.getNombre());
        clienteExistente.setApellido(clienteRequestDTO.getApellido());
        clienteExistente.setDocumento(clienteRequestDTO.getDocumento());
        clienteExistente.setCorreo(clienteRequestDTO.getCorreo());
        clienteExistente.setTelefono(clienteRequestDTO.getTelefono());
        // Relaciones actualizadas
        clienteExistente.setTipoDescuento(tipoDescuento);
        clienteExistente.setMembresia(membresia);

        Cliente clienteActualizado = clienteRepository.save(clienteExistente);

        return convertir_A_DTO(clienteActualizado);
    }

    // Eliminar cliente
    public void EliminarCliente(Integer id) {
        if (!clienteRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar, Cliente no encontrado con el ID: " + id);
        }
        clienteRepository.deleteById(id);
    }

    // Obtener cliente por ID
    public ClienteResponseDTO obtenerClientePorId(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con el ID: " + id));
        return convertir_A_DTO(cliente);
    }
}
