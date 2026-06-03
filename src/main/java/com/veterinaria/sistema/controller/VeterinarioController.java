package com.veterinaria.sistema.controller;

import com.veterinaria.sistema.dto.VeterinarioDTO;
import com.veterinaria.sistema.service.interfaces.IVeterinarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/veterinarios")
public class VeterinarioController {

    @Autowired
    private IVeterinarioService veterinarioService;

    @GetMapping
    public List<VeterinarioDTO> obtenerTodos() {
        return veterinarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeterinarioDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(veterinarioService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<VeterinarioDTO> crear(@RequestBody VeterinarioDTO dto) {
        return ResponseEntity.ok(veterinarioService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        veterinarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}