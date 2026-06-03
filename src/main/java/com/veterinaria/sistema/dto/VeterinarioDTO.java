package com.veterinaria.sistema.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class VeterinarioDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String telefono;
}