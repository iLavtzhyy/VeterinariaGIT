package com.veterinaria.sistema.service.implementation;

import com.veterinaria.sistema.dto.CitaDTO;
import com.veterinaria.sistema.entity.Cita;
import com.veterinaria.sistema.entity.Mascota;
import com.veterinaria.sistema.entity.Veterinario;
import com.veterinaria.sistema.repository.CitaRepository;
import com.veterinaria.sistema.repository.MascotaRepository;
import com.veterinaria.sistema.repository.VeterinarioRepository;
import com.veterinaria.sistema.service.interfaces.ICitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CitaServiceImpl implements ICitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private MascotaRepository mascotaRepository;

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Override
    public List<CitaDTO> listarTodas() {
        return citaRepository.findAll().stream().map(c -> new CitaDTO(
                c.getId(), c.getFechaHora(), c.getMotivo(), c.getEstado(),
                c.getMascota().getId(), c.getVeterinario().getId()
        )).collect(Collectors.toList());
    }

    @Override
    public CitaDTO guardar(CitaDTO dto) {
        Mascota mascota = mascotaRepository.findById(dto.getMascotaId())
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));

        Veterinario veterinario = veterinarioRepository.findById(dto.getVeterinarioId())
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado"));

        Cita cita = new Cita(null, dto.getFechaHora(), dto.getMotivo(), dto.getEstado(), mascota, veterinario);
        Cita guardada = citaRepository.save(cita);

        dto.setId(guardada.getId());
        return dto;
    }

    @Override
    public void eliminar(Long id) {
        citaRepository.deleteById(id);
    }
}