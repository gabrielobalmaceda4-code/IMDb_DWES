package org.es.educastur.givanbr90.imdb.repository;

import org.es.educastur.givanbr90.imdb.model.Movie;
import org.es.educastur.givanbr90.imdb.model.MovieList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repositorio para consultar y gestionar las listas de películas.
 */
public interface MovieListRepository extends JpaRepository<MovieList, Long> {

    // Obtiene las películas de una lista concreta, ordenadas alfabéticamente por título.
    @Query("""
            SELECT m
            FROM MovieList l
            JOIN l.movies m
            WHERE l.id = :listId
            ORDER BY m.name ASC
            """)
    List<Movie> findMoviesByListIdOrderByNameAsc(@Param("listId") Long listId);

    /*
    // Obtiene las listas de un usuario concreto, ordenadas desde la más reciente hasta la más antigua.
    List<MovieList> findByOwnerIdOrderByCreatedAtDesc(Long userId);

    // Comprueba si un usuario ya tiene una lista con ese nombre, ignorando las diferencias entre mayúsculas y minúsculas.
    boolean existsByOwnerIdAndNameIgnoreCase(Long userId, String name);

    // Elimina todas las listas pertenecientes a un usuario.
    void deleteByOwnerId(Long userId);
    */

}