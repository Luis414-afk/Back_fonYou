package com.fonyou.prueba.utils;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.core.io.Resource;

import com.fonyou.prueba.dto.PeliculaRequestDTO;
import com.fonyou.prueba.dto.PeliculaResponseDTO;
import com.fonyou.prueba.dto.PersonajeRequestDTO;
import com.fonyou.prueba.dto.PersonajeResponseDTO;
import com.fonyou.prueba.entity.PeliculasEntity;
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
    @Mapping(target = "rol", expression = "java(obtenerRolEnPelicula(entity))")
    PersonajeResponseDTO toDto(PersonajeEntity entity, FileStorageService fileStorageService);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "personajes", ignore = true)
    @Mapping(target = "imagenUrl", expression = "java(guardarImagen(dto, fileStorageService))")
    PeliculasEntity toEntity(PeliculaRequestDTO dto, FileStorageService fileStorageService);

    @Mapping(target = "imagen", expression = "java(obtenerImagen(entity, fileStorageService))")
    @Mapping(target = "tipo", source = "entity.tipo")
    PeliculaResponseDTO toDto(PeliculasEntity entity, FileStorageService fileStorageService);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "personajes", ignore = true)
    @Mapping(target = "imagenUrl", expression = "java(actualizarImagen(dto, fileStorageService, entity.getImagenUrl()))")
    void updateEntityFromDto(PeliculaRequestDTO dto, @MappingTarget PeliculasEntity entity,
            FileStorageService fileStorageService);

    default String actualizarImagen(PeliculaRequestDTO dto, FileStorageService fileStorageService,
            String currentImageUrl) {
        if (dto.getImagen() != null && !dto.getImagen().isEmpty()) {
            if (currentImageUrl != null) {
                fileStorageService.borrar(currentImageUrl);
            }
            return fileStorageService.guardar(dto.getImagen());
        }
        return currentImageUrl;
    }

    default String guardarImagen(PersonajeRequestDTO dto, FileStorageService fileStorageService) {
        if (dto.getImagen() != null && !dto.getImagen().isEmpty()) {
            return fileStorageService.guardar(dto.getImagen());
        }
        return null;
    }

    default String guardarImagen(PeliculaRequestDTO dto, FileStorageService fileStorageService) {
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

    default Resource obtenerImagen(PeliculasEntity entity, FileStorageService fileStorageService) {
        if (entity.getImagenUrl() != null && !entity.getImagenUrl().isEmpty()) {
            return fileStorageService.obtener(entity.getImagenUrl());
        }
        return null;
    }

    default String obtenerRolEnPelicula(PersonajeEntity entity) {
        if (entity.getPeliculas() != null && !entity.getPeliculas().isEmpty()) {
            return entity.getPeliculas().iterator().next().getRol();
        }
        return null;
    }

}