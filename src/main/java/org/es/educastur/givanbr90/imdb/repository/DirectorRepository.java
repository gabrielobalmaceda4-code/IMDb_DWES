package org.es.educastur.givanbr90.imdb.repository;

import org.es.educastur.givanbr90.imdb.model.Director;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repositorio para consultar y gestionar los directores
public interface DirectorRepository extends JpaRepository<Director, Integer> {

    // Busca directores cuyo nombre o apellido contenga el texto indicado
    // No distingue entre mayúsculas y minúsculas.
    List<Director> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String first,
            String last
    );

}
