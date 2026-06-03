package com.veterinaria.sistema.service.interfaces;

import com.veterinaria.sistema.dto.MascotaDTO;
import java.util.List;

public interface IMascotaService {
    List<MascotaDTO> listarTodas();
    MascotaDTO buscarPorId(Long id);
    MascotaDTO guardar(MascotaDTO mascotaDTO);
    void eliminar(Long id);
}