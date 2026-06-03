package com.veterinaria.sistema.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MascotaDTO {
    private Long id;
    private String nombre;
    private String especie;
    private String raza;
    private Integer edad;
    private Double peso;
    private Long clienteId; // Solo pasamos el ID del cliente para simplificar
}