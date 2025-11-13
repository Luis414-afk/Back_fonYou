package com.fonyou.prueba.services;

import java.util.List;

import com.fonyou.prueba.dto.PersonajeRequestDTO;
import com.fonyou.prueba.dto.PersonajeResponseDTO;
import com.fonyou.prueba.entity.PersonajeEntity;

public interface PersonajeService {
    
    List<PersonajeResponseDTO> findAll();
    
    List<PersonajeResponseDTO> findAllOrderedBy(String orderBy);
    
    PersonajeResponseDTO findById(Long id);
    
    PersonajeResponseDTO findByIdentificacion(String identificacion);
    
    PersonajeResponseDTO create(PersonajeRequestDTO personajeRequestDTO);
    
    PersonajeResponseDTO update(Long id, PersonajeRequestDTO personajeRequestDTO);
    
    void delete(Long id);
    
    List<PersonajeResponseDTO> search(String searchTerm);
    
    // Método para convertir Entity a DTO
    PersonajeResponseDTO convertToDTO(PersonajeEntity personaje);
    
    // Método para convertir DTO a Entity
    PersonajeEntity convertToEntity(PersonajeRequestDTO personajeRequestDTO);
}