package org.es.educastur.givanbr90.imdb.repository;

import org.es.educastur.givanbr90.imdb.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio para consultar y gestionar los papeles de los actores.
 */
public interface RoleRepository extends JpaRepository<Role, Integer> {

    // Busca los papeles de una película concreta, ordenados por apellido y nombre del actor.
    List<Role> findByMovieIdOrderByActorLastNameAscActorFirstNameAsc(Integer movieId);

    // Busca los papeles de un actor concreto, ordenados por año de estreno y título de película.
    List<Role> findByActorIdOrderByMovieYearAscMovieNameAsc(Integer actorId);

}


