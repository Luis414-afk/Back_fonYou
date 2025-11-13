package com.fonyou.prueba.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fonyou.prueba.entity.PersonajeEntity;

@Repository
public interface PersonajeRepository extends JpaRepository<PersonajeEntity, Long> {

    Optional<PersonajeEntity> findByIdentificacion(String identificacion);

    List<PersonajeEntity> findAllByOrderByNombreAsc();

    List<PersonajeEntity> findAllByOrderByFechaCreacionAsc();

    List<PersonajeEntity> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByIdentificacion(String identificacion);

    boolean existsByIdentificacionAndIdNot(String identificacion, Long id);

    @Query("SELECT p FROM PersonajeEntity p WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(p.rol) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<PersonajeEntity> searchByNombreOrRol(@Param("searchTerm") String searchTerm);
}