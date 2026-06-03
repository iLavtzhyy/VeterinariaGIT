package com.veterinaria.sistema.service.implementation;

import com.veterinaria.sistema.dto.MascotaDTO;
import com.veterinaria.sistema.entity.Cliente;
import com.veterinaria.sistema.entity.Mascota;
import com.veterinaria.sistema.repository.ClienteRepository;
import com.veterinaria.sistema.repository.MascotaRepository;
import com.veterinaria.sistema.service.interfaces.IMascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MascotaServiceImpl implements IMascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public List<MascotaDTO> listarTodas() {
        return mascotaRepository.findAll().stream().map(m -> new MascotaDTO(
                m.getId(), m.getNombre(), m.getEspecie(), m.getRaza(), m.getEdad(), m.getPeso(), m.getCliente().getId()
        )).collect(Collectors.toList());
    }

    @Override
    public MascotaDTO buscarPorId(Long id) {
        Mascota m = mascotaRepository.findById(id).orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        return new MascotaDTO(m.getId(), m.getNombre(), m.getEspecie(), m.getRaza(), m.getEdad(), m.getPeso(), m.getCliente().getId());
    }

    @Override
    public MascotaDTO guardar(MascotaDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        // CORREGIDO: Eliminamos el último 'null' para que tenga exactamente 7 parámetros
        Mascota m = new Mascota(
                null,
                dto.getNombre(),
                dto.getEspecie(),
                dto.getRaza(),
                dto.getEdad(),
                dto.getPeso(),
                cliente
        );

        Mascota guardada = mascotaRepository.save(m);
        dto.setId(guardada.getId());
        return dto;
    }

    @Override
    public void eliminar(Long id) {
        mascotaRepository.deleteById(id);
    }
}