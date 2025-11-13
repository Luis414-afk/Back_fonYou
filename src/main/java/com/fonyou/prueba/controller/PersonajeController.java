package com.fonyou.prueba.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fonyou.prueba.dto.PersonajeRequestDTO;
import com.fonyou.prueba.dto.PersonajeResponseDTO;
import com.fonyou.prueba.exception.ApiError;
import com.fonyou.prueba.services.PersonajeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/personajes")
@Tag(name = "Personajes", description = "API para gestión de personajes")
public class PersonajeController {

    @Autowired
    private PersonajeService personajeService;

    @Operation(summary = "Obtener todos los personajes", description = "Retorna una lista de todos los personajes. Opcionalmente se puede ordenar por un campo específico.")
    @ApiResponse(responseCode = "200", description = "Lista de personajes obtenida exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonajeResponseDTO.class)))
    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @GetMapping
    public ResponseEntity<List<PersonajeResponseDTO>> getAllPersonajes(
            @Parameter(description = "Campo por el cual ordenar los resultados (opcional)", example = "nombre") @RequestParam(required = false) String orderBy) {
        List<PersonajeResponseDTO> personajes;
        if (orderBy != null && !orderBy.isEmpty()) {
            personajes = personajeService.findAllOrderedBy(orderBy);
        } else {
            personajes = personajeService.findAll();
        }
        return ResponseEntity.ok(personajes);
    }

    @Operation(summary = "Obtener personaje por ID", description = "Retorna un personaje específico basado en su ID")
    @ApiResponse(responseCode = "200", description = "Personaje encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonajeResponseDTO.class)))
    @ApiResponse(responseCode = "404", description = "Personaje no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @GetMapping("/{id}")
    public ResponseEntity<PersonajeResponseDTO> getPersonajeById(
            @Parameter(description = "ID del personaje", example = "1") @PathVariable Long id) {
        PersonajeResponseDTO personaje = personajeService.findById(id);
        return ResponseEntity.ok(personaje);
    }

    @Operation(summary = "Obtener personaje por identificación", description = "Retorna un personaje específico basado en su número de identificación")
    @ApiResponse(responseCode = "200", description = "Personaje encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonajeResponseDTO.class)))
    @ApiResponse(responseCode = "404", description = "Personaje no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @GetMapping("/identificacion/{identificacion}")
    public ResponseEntity<PersonajeResponseDTO> getPersonajeByIdentificacion(
            @Parameter(description = "Número de identificación del personaje", example = "123456789") @PathVariable String identificacion) {
        PersonajeResponseDTO personaje = personajeService.findByIdentificacion(identificacion);
        return ResponseEntity.ok(personaje);
    }

    @Operation(summary = "Buscar personajes", description = "Busca personajes que coincidan con el criterio de búsqueda proporcionado")
    @ApiResponse(responseCode = "200", description = "Búsqueda realizada exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonajeResponseDTO.class)))
    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @GetMapping("/search")
    public ResponseEntity<List<PersonajeResponseDTO>> searchPersonajes(
            @Parameter(description = "Término de búsqueda", example = "superman", required = true) @RequestParam String q) {
        List<PersonajeResponseDTO> personajes = personajeService.search(q);
        return ResponseEntity.ok(personajes);
    }

    @Operation(summary = "Crear un nuevo personaje", description = "Crea un nuevo personaje con la información proporcionada")
    @ApiResponse(responseCode = "201", description = "Personaje creado exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonajeResponseDTO.class)))
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<PersonajeResponseDTO> createPersonaje(
            @Parameter(description = "Datos del personaje a crear", required = true) @Valid @ModelAttribute PersonajeRequestDTO personajeRequestDTO) {
        PersonajeResponseDTO createdPersonaje = personajeService.create(personajeRequestDTO);
        return new ResponseEntity<>(createdPersonaje, HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar un personaje existente", description = "Actualiza la información de un personaje existente basado en su ID")
    @ApiResponse(responseCode = "200", description = "Personaje actualizado exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonajeResponseDTO.class)))
    @ApiResponse(responseCode = "404", description = "Personaje no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<PersonajeResponseDTO> updatePersonaje(
            @Parameter(description = "ID del personaje a actualizar", example = "1") @PathVariable Long id,
            @Parameter(description = "Datos actualizados del personaje", required = true) @Valid @ModelAttribute PersonajeRequestDTO personajeRequestDTO) {

        PersonajeResponseDTO updatedPersonaje = personajeService.update(id, personajeRequestDTO);
        return ResponseEntity.ok(updatedPersonaje);
    }

    @Operation(summary = "Eliminar un personaje", description = "Elimina un personaje existente basado en su ID")
    @ApiResponse(responseCode = "204", description = "Personaje eliminado exitosamente")
    @ApiResponse(responseCode = "404", description = "Personaje no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiError.class)))
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePersonaje(
            @Parameter(description = "ID del personaje a eliminar", example = "1") @PathVariable Long id) {
        personajeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}