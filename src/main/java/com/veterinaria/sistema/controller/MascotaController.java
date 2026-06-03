package com.veterinaria.sistema.controller;

import com.veterinaria.sistema.dto.MascotaDTO;
import com.veterinaria.sistema.service.interfaces.IMascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaController {

    @Autowired
    private IMascotaService mascotaService;

    @GetMapping
    public List<MascotaDTO> obtenerTodas() {
        return mascotaService.listarTodas();
    }

    @PostMapping
    public ResponseEntity<MascotaDTO> crear(@RequestBody MascotaDTO dto) {
        return ResponseEntity.ok(mascotaService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        mascotaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}