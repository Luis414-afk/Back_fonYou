package com.fonyou.prueba.dto;

import java.time.LocalDate;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class PeliculaRequestDTO {
    private String nombre;
    private LocalDate fecha;
    private MultipartFile imagen;
    private String tipo;
    private String genero;
    private String director;
}
