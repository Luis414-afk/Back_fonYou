package com.fonyou.prueba.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fonyou.prueba.entity.PersonajePeliculaEntity;

@Repository
public interface PersonajePeliculaRepository extends JpaRepository<PersonajePeliculaEntity, Long> {

    Optional<PersonajePeliculaEntity> findByPersonajeIdAndPeliculaId(Long personajeId, Long peliculaId);

    List<PersonajePeliculaEntity> findByPeliculaId(Long peliculaId);

    List<PersonajePeliculaEntity> findByPersonajeId(Long personajeId);
}