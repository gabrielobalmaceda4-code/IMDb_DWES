
package org.es.educastur.givanbr90.imdb.repository;

import org.es.educastur.givanbr90.imdb.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio para consultar y gestionar las películas.
 * Las consultas y ordenaciones se realizan directamente en la base de datos.
 */
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    // CU-01: obtiene las diez películas mejor valoradas.
    // Excluye las películas que no tienen valoración.
    // Si hay empate, ordena los títulos alfabéticamente.
    List<Movie> findTop10ByRatingIsNotNullOrderByRatingDescNameAsc();

    // CU-05: obtiene las películas dirigidas por un director concreto.
    // Se ordenan por año de estreno ascendente.
    List<Movie> findByDirectorsIdOrderByYearAsc(Integer directorId);

}


