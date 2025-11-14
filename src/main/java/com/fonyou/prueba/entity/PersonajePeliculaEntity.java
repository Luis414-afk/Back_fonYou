package com.fonyou.prueba.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "personaje_pelicula", uniqueConstraints = @UniqueConstraint(columnNames = { "personaje_id",
        "pelicula_id" }))
public class PersonajePeliculaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personaje_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private PersonajeEntity personaje;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pelicula_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private PeliculasEntity pelicula;

    @Column(name = "rol", nullable = false)
    private String rol;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    public void setPersonaje(PersonajeEntity personaje) {
        this.personaje = personaje;
        if (personaje != null && !personaje.getPeliculas().contains(this)) {
            personaje.getPeliculas().add(this);
        }
    }

    public void setPelicula(PeliculasEntity pelicula) {
        this.pelicula = pelicula;
        if (pelicula != null && !pelicula.getPersonajes().contains(this)) {
            pelicula.getPersonajes().add(this);
        }
    }
}