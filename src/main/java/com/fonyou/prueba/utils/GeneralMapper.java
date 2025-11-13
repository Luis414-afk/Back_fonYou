package com.fonyou.prueba.utils;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.core.io.Resource;

import com.fonyou.prueba.dto.PersonajeRequestDTO;
import com.fonyou.prueba.dto.PersonajeResponseDTO;
import com.fonyou.prueba.entity.PersonajeEntity;
import com.fonyou.prueba.services.impl.FileStorageService;

@Mapper(componentModel = "spring", uses = FileStorageService.class)
public interface GeneralMapper {

    @Mapping(target = "imagenUrl", expression = "java(guardarImagen(dto, fileStorageService))")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    PersonajeEntity toEntity(PersonajeRequestDTO dto, FileStorageService fileStorageService);

    @Mapping(target = "imagen", expression = "java(obtenerImagen(entity, fileStorageService))")
    PersonajeResponseDTO toDto(PersonajeEntity entity, FileStorageService fileStorageService);

    default String guardarImagen(PersonajeRequestDTO dto, FileStorageService fileStorageService) {
        if (dto.getImagen() != null && !dto.getImagen().isEmpty()) {
            return fileStorageService.guardar(dto.getImagen());
        }
        return null;
    }

    default Resource obtenerImagen(PersonajeEntity entity, FileStorageService fileStorageService) {
        if (entity.getImagenUrl() != null && !entity.getImagenUrl().isEmpty()) {
            return fileStorageService.obtener(entity.getImagenUrl());
        }
        return null;
    }
}