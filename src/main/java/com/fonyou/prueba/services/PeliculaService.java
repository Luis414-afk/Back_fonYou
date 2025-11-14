package com.fonyou.prueba.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fonyou.prueba.dto.PeliculaRequestDTO;
import com.fonyou.prueba.dto.PeliculaResponseDTO;

public interface PeliculaService {

    List<PeliculaResponseDTO> getAllPeliculas();

    Page<PeliculaResponseDTO> getAllPeliculas(Pageable pageable);

    PeliculaResponseDTO createPelicula(PeliculaRequestDTO peliculaDTO);

    PeliculaResponseDTO updatePelicula(Long id, PeliculaRequestDTO peliculaDTO);

    void deletePelicula(Long id);
}
