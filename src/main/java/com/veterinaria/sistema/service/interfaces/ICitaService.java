package com.veterinaria.sistema.service.interfaces;

import com.veterinaria.sistema.dto.CitaDTO;
import java.util.List;

public interface ICitaService {
    List<CitaDTO> listarTodas();
    CitaDTO guardar(CitaDTO citaDTO);
    void eliminar(Long id);
}