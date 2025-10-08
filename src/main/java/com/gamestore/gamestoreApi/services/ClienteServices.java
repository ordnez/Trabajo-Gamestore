package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.ClienteRequestDTO;
import com.gamestore.gamestoreApi.dtos.ClienteResponseDTO;
import com.gamestore.gamestoreApi.entities.Cliente;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.ClienteRepository;

@Service // indica la lógica del negocio
public class ClienteServices {
    
    private final ClienteRepository clienteRepository;

    // Inyección de dependencias por constructor
    public ClienteServices(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    // Crear un nuevo cliente
    public ClienteResponseDTO CrearCliente(ClienteRequestDTO clienteRequestDTO){
        Cliente nuevoCliente = new Cliente();
        nuevoCliente.setNombre(clienteRequestDTO.getNombre());
        nuevoCliente.setApellido(clienteRequestDTO.getApellido());
        nuevoCliente.setDocumento(clienteRequestDTO.getDocumento());
        nuevoCliente.setCorreo(clienteRequestDTO.getCorreo());
        nuevoCliente.setTelefono(clienteRequestDTO.getTelefono());

        Cliente clienteGuardado = clienteRepository.save(nuevoCliente);

        return convertir_A_DTO(clienteGuardado);
    }

    // Obtener todos los clientes
    public List<ClienteResponseDTO> ObtenerTodosLosClientes(){
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    // Convertir entidad a DTO
    private ClienteResponseDTO convertir_A_DTO(Cliente cliente){
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setApellido(cliente.getApellido());
        dto.setDocumento(cliente.getDocumento());
        dto.setCorreo(cliente.getCorreo());
        dto.setTelefono(cliente.getTelefono());

        return dto;
    }

    // Actualizar cliente
    public ClienteResponseDTO ActualizarCliente(Integer id, ClienteRequestDTO clienteRequestDTO){
        Cliente clienteExistente = clienteRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con el ID: " + id));

        clienteExistente.setNombre(clienteRequestDTO.getNombre());
        clienteExistente.setApellido(clienteRequestDTO.getApellido());
        clienteExistente.setDocumento(clienteRequestDTO.getDocumento());
        clienteExistente.setCorreo(clienteRequestDTO.getCorreo());
        clienteExistente.setTelefono(clienteRequestDTO.getTelefono());

        Cliente clienteActualizado = clienteRepository.save(clienteExistente);

        return convertir_A_DTO(clienteActualizado);
    }

    // Eliminar cliente
    public void EliminarCliente(Integer id){
        if (!clienteRepository.existsById(id)){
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
