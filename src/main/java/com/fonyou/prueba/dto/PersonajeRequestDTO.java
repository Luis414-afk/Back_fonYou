package com.fonyou.prueba.dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonajeRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 255, message = "El nombre no puede exceder 255 caracteres")
    private String nombre;

    @NotBlank(message = "La identificación es obligatoria")
    @Size(max = 100, message = "La identificación no puede exceder 100 caracteres")
    private String identificacion;

    private MultipartFile imagen;

    @NotBlank(message = "El rol es obligatorio")
    @Size(max = 100, message = "El rol no puede exceder 100 caracteres")
    private String rol;

    private String descripcion;

    private Long idPelicula;

}