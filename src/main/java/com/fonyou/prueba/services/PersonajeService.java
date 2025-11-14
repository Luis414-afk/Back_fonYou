package com.fonyou.prueba.services;

import java.util.List;

import com.fonyou.prueba.dto.PersonajeRequestDTO;
import com.fonyou.prueba.dto.PersonajeResponseDTO;
import com.fonyou.prueba.entity.PersonajeEntity;

public interface PersonajeService {

    List<PersonajeResponseDTO> findAll(Long idPelicula);

    List<PersonajeResponseDTO> findAllOrderedBy(String orderBy, Long idPelicula);

    PersonajeResponseDTO findById(Long id);

    PersonajeResponseDTO findByIdentificacion(String identificacion);

    PersonajeResponseDTO create(PersonajeRequestDTO personajeRequestDTO);

    PersonajeResponseDTO update(Long id, PersonajeRequestDTO personajeRequestDTO);

    void delete(Long id);

    PersonajeResponseDTO convertToDTO(PersonajeEntity personaje);

    PersonajeEntity convertToEntity(PersonajeRequestDTO personajeRequestDTO);
}