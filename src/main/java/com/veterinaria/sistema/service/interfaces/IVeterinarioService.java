package com.veterinaria.sistema.service.interfaces;

import com.veterinaria.sistema.dto.VeterinarioDTO;
import java.util.List;

public interface IVeterinarioService {
    List<VeterinarioDTO> listarTodos();
    VeterinarioDTO buscarPorId(Long id);
    VeterinarioDTO guardar(VeterinarioDTO veterinarioDTO);
    void eliminar(Long id);
}