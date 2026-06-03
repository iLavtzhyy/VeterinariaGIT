package com.veterinaria.sistema.service.implementation;

import com.veterinaria.sistema.dto.ClienteDTO;
import com.veterinaria.sistema.entity.Cliente;
import com.veterinaria.sistema.repository.ClienteRepository;
import com.veterinaria.sistema.service.interfaces.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl implements IClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public List<ClienteDTO> listarTodos() {
        return clienteRepository.findAll().stream().map(c -> new ClienteDTO(
                c.getId(), c.getNombre(), c.getApellido(), c.getTelefono(), c.getEmail()
        )).collect(Collectors.toList());
    }

    @Override
    public ClienteDTO buscarPorId(Long id) {
        Cliente c = clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        return new ClienteDTO(c.getId(), c.getNombre(), c.getApellido(), c.getTelefono(), c.getEmail());
    }

    @Override
    public ClienteDTO guardar(ClienteDTO dto) {
        Cliente c = new Cliente(null, dto.getNombre(), dto.getApellido(), dto.getTelefono(), dto.getEmail(), null);
        Cliente guardado = clienteRepository.save(c);
        dto.setId(guardado.getId());
        return dto;
    }

    @Override
    public ClienteDTO actualizar(Long id, ClienteDTO dto) {
        Cliente c = clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        c.setNombre(dto.getNombre());
        c.setApellido(dto.getApellido());
        c.setTelefono(dto.getTelefono());
        c.setEmail(dto.getEmail());
        clienteRepository.save(c);
        return dto;
    }

    @Override
    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
}