package com.fonyou.prueba.services.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import com.fonyou.prueba.dto.PersonajeRequestDTO;
import com.fonyou.prueba.dto.PersonajeResponseDTO;
import com.fonyou.prueba.entity.PeliculasEntity;
import com.fonyou.prueba.entity.PersonajeEntity;
import com.fonyou.prueba.entity.PersonajePeliculaEntity;
import com.fonyou.prueba.exception.ApiException;
import com.fonyou.prueba.exception.EMensajeException;
import com.fonyou.prueba.repository.PeliculaRepository;
import com.fonyou.prueba.repository.PersonajePeliculaRepository;
import com.fonyou.prueba.repository.PersonajeRepository;
import com.fonyou.prueba.services.PersonajeService;
import com.fonyou.prueba.utils.GeneralMapper;

@Service
public class PersonajeServiceImpl implements PersonajeService {

    @Autowired
    private PersonajeRepository personajeRepository;

    @Autowired
    private FileStorageService fileStorageService;

    @Autowired
    private PersonajePeliculaRepository personajePeliculaRepository;

    @Autowired
    private PeliculaRepository peliculaRepository;

    @Autowired
    private GeneralMapper generalMapper;

    @Override
    @Cacheable(value = "personajes", key = "'pelicula_' + #idPelicula")
    public List<PersonajeResponseDTO> findAll(Long idPelicula) {
        return findAllFilteredByPelicula(null, idPelicula);
    }

    @Override
    @Cacheable(value = "personajes", key = "'pelicula_' + #idPelicula + '_' + #orderBy")
    public List<PersonajeResponseDTO> findAllOrderedBy(String orderBy, Long idPelicula) {
        return findAllFilteredByPelicula(orderBy, idPelicula);
    }

    private List<PersonajeResponseDTO> findAllFilteredByPelicula(String orderBy, Long idPelicula) {
        try {
            List<PersonajeEntity> personajes;
            switch (orderBy != null ? orderBy.toLowerCase(Locale.ROOT) : "") {
                case "nombre":
                    personajes = personajeRepository.findAllByPeliculaIdOrderByNombre(idPelicula);
                    break;
                case "fecha":
                    personajes = personajeRepository.findAllByPeliculaIdOrderByFechaCreacion(idPelicula);
                    break;
                default:
                    personajes = personajeRepository.findAllByPeliculaId(idPelicula);
            }

            return personajes.stream()
                    .map(t -> generalMapper.toDto(t, fileStorageService))
                    .toList();
        } catch (Exception e) {
            String mensaje = idPelicula != null ? "Error al obtener personajes de la película ID: " + idPelicula
                    : "Error al obtener la lista de personajes";
            throw new ApiException(mensaje, EMensajeException.E500, e);
        }
    }

    @Override
    @Cacheable(value = "personaje", key = "#id")
    public PersonajeResponseDTO findById(Long id) {
        PersonajeEntity personaje = personajeRepository.findById(id)
                .orElseThrow(() -> new ApiException("Personaje no encontrado con id: " + id,
                        EMensajeException.E404));
        return generalMapper.toDto(personaje, fileStorageService);
    }

    @Override
    @Cacheable(value = "personaje", key = "#identificacion")
    public PersonajeResponseDTO findByIdentificacion(String identificacion) {
        PersonajeEntity personaje = personajeRepository.findByIdentificacion(identificacion)
                .orElseThrow(() -> new ApiException("Personaje no encontrado con identificación: " + identificacion,
                        EMensajeException.E404));
        return generalMapper.toDto(personaje, fileStorageService);
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "personajes", allEntries = true),
            @CacheEvict(value = "personaje", allEntries = true)
    })
    public PersonajeResponseDTO create(PersonajeRequestDTO personajeRequestDTO) {
        try {
            if (personajeRepository.existsByIdentificacion(personajeRequestDTO.getIdentificacion())) {
                throw new ApiException(
                        "Ya existe un personaje con la identificación: " + personajeRequestDTO.getIdentificacion(),
                        EMensajeException.E400);
            }

            PersonajeEntity personaje = generalMapper.toEntity(personajeRequestDTO, fileStorageService);
            PersonajeEntity savedPersonaje = personajeRepository.save(personaje);

            if (personajeRequestDTO.getIdPelicula() != null) {
                PeliculasEntity pelicula = peliculaRepository.findById(personajeRequestDTO.getIdPelicula())
                        .orElseThrow(() -> new ApiException("Película no encontrada", EMensajeException.E404));

                PersonajePeliculaEntity relacion = PersonajePeliculaEntity.builder()
                        .personaje(savedPersonaje)
                        .pelicula(pelicula)
                        .rol(personajeRequestDTO.getRol())
                        .fechaCreacion(LocalDateTime.now())
                        .build();

                personajePeliculaRepository.save(relacion);
            }
            return generalMapper.toDto(savedPersonaje, fileStorageService);
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiException("Error al crear el personaje",
                    EMensajeException.E500, e);
        }
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "personajes", allEntries = true),
            @CacheEvict(value = "personaje", allEntries = true)
    })
    public PersonajeResponseDTO update(Long id, PersonajeRequestDTO personajeRequestDTO) {
        try {
            PersonajeEntity existingPersonaje = personajeRepository.findById(id)
                    .orElseThrow(() -> new ApiException("Personaje no encontrado con id: " + id,
                            EMensajeException.E404));
            if (personajeRepository.existsByIdentificacionAndIdNot(personajeRequestDTO.getIdentificacion(), id)) {
                throw new ApiException(
                        "Ya existe otro personaje con la identificación: " + personajeRequestDTO.getIdentificacion(),
                        EMensajeException.E400);
            }
            if (personajeRequestDTO.getImagen() != null && !personajeRequestDTO.getImagen().isEmpty()) {
                // if (existingPersonaje.getImagenUrl() != null &&
                // !existingPersonaje.getImagenUrl().isEmpty()) {
                // fileStorageService.borrar(existingPersonaje.getImagenUrl());
                // }
                String nuevaImagenUrl = fileStorageService.guardar(personajeRequestDTO.getImagen());
                existingPersonaje.setImagenUrl(nuevaImagenUrl);
            }
            existingPersonaje.setNombre(personajeRequestDTO.getNombre());
            existingPersonaje.setIdentificacion(personajeRequestDTO.getIdentificacion());
            // existingPersonaje.setRol(personajeRequestDTO.getRol());
            existingPersonaje.setDescripcion(personajeRequestDTO.getDescripcion());

            PersonajeEntity updatedPersonaje = personajeRepository.save(existingPersonaje);
            return generalMapper.toDto(updatedPersonaje, fileStorageService);
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiException("Error al actualizar el personaje con id: " + id,
                    EMensajeException.E500, e);
        }
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "personajes", allEntries = true),
            @CacheEvict(value = "personaje", allEntries = true)
    })
    public void delete(Long id) {
        try {
            if (!personajeRepository.existsById(id)) {
                throw new ApiException("Personaje no encontrado con id: " + id,
                        EMensajeException.E404);
            }
            personajeRepository.deleteById(id);
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiException("Error al eliminar el personaje con id: " + id,
                    EMensajeException.E500, e);
        }
    }

    @Override
    public PersonajeResponseDTO convertToDTO(PersonajeEntity personaje) {
        return generalMapper.toDto(personaje, fileStorageService);
    }

    @Override
    public PersonajeEntity convertToEntity(PersonajeRequestDTO personajeRequestDTO) {
        return generalMapper.toEntity(personajeRequestDTO, fileStorageService);
    }
}