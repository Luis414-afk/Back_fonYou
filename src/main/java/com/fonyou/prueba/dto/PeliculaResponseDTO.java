package com.fonyou.prueba.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.core.io.Resource;

import lombok.Data;

@Data
public class PeliculaResponseDTO {
    private Long id;
    private String nombre;
    private LocalDate fecha;
    private Resource imagen;
    private String imagenUrl;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    private String tipo;
    private String genero;
    private String director;
}