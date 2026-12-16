package org.es.educastur.givanbr90.imdb.repository;

import org.es.educastur.givanbr90.imdb.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repositorio para consultar y gestionar los actores
public interface ActorRepository extends JpaRepository<Actor, Integer> {

    // Busca un actor por nombre y apellido, ignorando mayúsculas y minúsculas.
    // Ignora mayúsculas y minúsculas
    List<Actor> findByFirstNameIgnoreCaseAndLastNameIgnoreCase(
            String firstName,
            String lastName
    );
}