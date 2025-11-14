package com.fonyou.prueba.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fonyou.prueba.entity.PeliculasEntity;

@Repository
public interface PeliculaRepository extends JpaRepository<PeliculasEntity, Long> {
}
