package com.veterinaria.sistema.service.implementation;

import com.veterinaria.sistema.dto.VeterinarioDTO;
import com.veterinaria.sistema.entity.Veterinario;
import com.veterinaria.sistema.repository.VeterinarioRepository;
import com.veterinaria.sistema.service.interfaces.IVeterinarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VeterinarioServiceImpl implements IVeterinarioService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Override
    public List<VeterinarioDTO> listarTodos() {
        return veterinarioRepository.findAll().stream().map(v -> new VeterinarioDTO(
                v.getId(), v.getNombre(), v.getApellido(), v.getEspecialidad(), v.getTelefono()
        )).collect(Collectors.toList());
    }

    @Override
    public VeterinarioDTO buscarPorId(Long id) {
        Veterinario v = veterinarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado"));
        return new VeterinarioDTO(v.getId(), v.getNombre(), v.getApellido(), v.getEspecialidad(), v.getTelefono());
    }

    @Override
    public VeterinarioDTO guardar(VeterinarioDTO dto) {
        Veterinario v = new Veterinario(null, dto.getNombre(), dto.getApellido(), dto.getEspecialidad(), dto.getTelefono(), null);
        Veterinario guardado = veterinarioRepository.save(v);
        dto.setId(guardado.getId());
        return dto;
    }

    @Override
    public void eliminar(Long id) {
        veterinarioRepository.deleteById(id);
    }
}