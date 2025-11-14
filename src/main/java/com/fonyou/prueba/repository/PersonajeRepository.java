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

    @Query("SELECT DISTINCT p FROM PersonajeEntity p JOIN p.peliculas pp JOIN pp.pelicula pel WHERE pel.id = :idPelicula ORDER BY p.nombre ASC")
    List<PersonajeEntity> findAllByPeliculaIdOrderByNombre(@Param("idPelicula") Long idPelicula);

    @Query("SELECT DISTINCT p FROM PersonajeEntity p JOIN p.peliculas pp JOIN pp.pelicula pel WHERE pel.id = :idPelicula ORDER BY p.fechaCreacion ASC")
    List<PersonajeEntity> findAllByPeliculaIdOrderByFechaCreacion(@Param("idPelicula") Long idPelicula);

    @Query("SELECT p FROM PersonajeEntity p JOIN FETCH p.peliculas pp JOIN FETCH pp.pelicula pel WHERE pel.id = :idPelicula")
    List<PersonajeEntity> findAllByPeliculaId(@Param("idPelicula") Long idPelicula);

    boolean existsByIdentificacion(String identificacion);

    boolean existsByIdentificacionAndIdNot(String identificacion, Long id);

}