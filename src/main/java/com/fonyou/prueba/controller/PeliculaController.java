package com.fonyou.prueba.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fonyou.prueba.dto.PeliculaRequestDTO;
import com.fonyou.prueba.dto.PeliculaResponseDTO;
import com.fonyou.prueba.services.PeliculaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para la gestión de películas.
 * Proporciona operaciones CRUD para el manejo de películas en el sistema.
 * 
 * @author Luis Alberto Alarcon Villa
 * @version 1.0
 */
@RestController
@RequestMapping("/api/peliculas")
@RequiredArgsConstructor
@CrossOrigin
@Tag(name = "Películas", description = "API para la gestión de películas")
public class PeliculaController {

    private final PeliculaService peliculaService;

    @Operation(summary = "Obtener todas las películas", description = "Retorna una lista con todas las películas disponibles en el sistema")
    @ApiResponse(responseCode = "200", description = "Lista de películas obtenida exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PeliculaResponseDTO.class)))
    @GetMapping
    public ResponseEntity<List<PeliculaResponseDTO>> getAllPeliculas() {
        List<PeliculaResponseDTO> peliculas = peliculaService.getAllPeliculas();
        return ResponseEntity.ok(peliculas);
    }

    @Operation(summary = "Crear una nueva película", description = "Crea una nueva película con los datos proporcionados")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Película creada exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PeliculaResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content)
    })
    @PostMapping
    public ResponseEntity<PeliculaResponseDTO> createPelicula(
            @Parameter(description = "Datos de la película a crear", required = true) @Valid @ModelAttribute PeliculaRequestDTO peliculaRequestDTO) {
        PeliculaResponseDTO createdPelicula = peliculaService.createPelicula(peliculaRequestDTO);
        return new ResponseEntity<>(createdPelicula, HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar una película existente", description = "Actualiza los datos de una película específica basado en su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Película actualizada exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PeliculaResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Película no encontrada", content = @Content)
    })
    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<PeliculaResponseDTO> updatePelicula(
            @Parameter(description = "ID de la película a actualizar", required = true) @PathVariable Long id,
            @Parameter(description = "Nuevos datos de la película", required = true) @Valid @ModelAttribute PeliculaRequestDTO peliculaRequestDTO) {
        PeliculaResponseDTO updatedPelicula = peliculaService.updatePelicula(id, peliculaRequestDTO);
        return ResponseEntity.ok(updatedPelicula);
    }

    @Operation(summary = "Eliminar una película", description = "Elimina una película específica del sistema basado en su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Película eliminada exitosamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Película no encontrada", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePelicula(
            @Parameter(description = "ID de la película a eliminar", required = true) @PathVariable Long id) {
        peliculaService.deletePelicula(id);
        return ResponseEntity.noContent().build();
    }
}