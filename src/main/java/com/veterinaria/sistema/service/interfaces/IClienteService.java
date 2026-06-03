package com.veterinaria.sistema.service.interfaces;

import com.veterinaria.sistema.dto.ClienteDTO;
import java.util.List;

public interface IClienteService {
    List<ClienteDTO> listarTodos();
    ClienteDTO buscarPorId(Long id);
    ClienteDTO guardar(ClienteDTO clienteDTO);
    ClienteDTO actualizar(Long id, ClienteDTO clienteDTO);
    void eliminar(Long id);
}