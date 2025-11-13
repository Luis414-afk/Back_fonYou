package com.fonyou.prueba.dto;

import java.time.LocalDateTime;

import org.springframework.core.io.Resource;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class PersonajeResponseDTO {

    private Long id;
    private String nombre;
    private String identificacion;
    private Resource imagen;
    private String rol;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

}