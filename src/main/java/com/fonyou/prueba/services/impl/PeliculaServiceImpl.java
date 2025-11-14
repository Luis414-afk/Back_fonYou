package com.fonyou.prueba.services.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fonyou.prueba.dto.PeliculaRequestDTO;
import com.fonyou.prueba.dto.PeliculaResponseDTO;
import com.fonyou.prueba.entity.PeliculasEntity;
import com.fonyou.prueba.repository.PeliculaRepository;
import com.fonyou.prueba.services.PeliculaService;
import com.fonyou.prueba.utils.GeneralMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final GeneralMapper mapper;
    private final FileStorageService fileStorageService;

    @Override
    @Transactional(readOnly = true)
    public List<PeliculaResponseDTO> getAllPeliculas() {
        return peliculaRepository.findAll().stream()
                .map(t -> mapper.toDto(t, fileStorageService))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PeliculaResponseDTO> getAllPeliculas(Pageable pageable) {
        return peliculaRepository.findAll(pageable)
                .map(t -> mapper.toDto(t, fileStorageService));
    }

    @Override
    @Transactional
    public PeliculaResponseDTO createPelicula(PeliculaRequestDTO peliculaDTO) {
        PeliculasEntity entity = mapper.toEntity(peliculaDTO, fileStorageService);
        PeliculasEntity savedEntity = peliculaRepository.save(entity);
        return mapper.toDto(savedEntity, fileStorageService);
    }

    @Override
    @Transactional
    public PeliculaResponseDTO updatePelicula(Long id, PeliculaRequestDTO peliculaDTO) {
        PeliculasEntity existingEntity = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Película no encontrada con id: " + id));

        mapper.updateEntityFromDto(peliculaDTO, existingEntity, fileStorageService);

        PeliculasEntity updatedEntity = peliculaRepository.save(existingEntity);
        return mapper.toDto(updatedEntity, fileStorageService);
    }

    @Override
    @Transactional
    public void deletePelicula(Long id) {
        PeliculasEntity entity = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Película no encontrada con id: " + id));
        peliculaRepository.delete(entity);
    }

}