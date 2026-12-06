package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

// Repositorio para consultar y gestionar las películas
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    // 5.1: Busca las diez películas mejor valoradas
    // En caso de empate, las ordena alfabéticamente por título.
    List<Movie> findTop10ByOrderByRatingDescNameAsc();

    // 5.2: Busca películas cuyo título contiene el texto indicado
    // sin distinguir entre mayúsculas y minúsculas.
    List<Movie> findByNameContainingIgnoreCaseOrderByNameAsc(String name);

    // 5.2: Busca películas de un género concreto
    // ordenadas por valoración descendente.
    List<Movie> findByGenresNameIgnoreCaseOrderByRatingDesc(String genreName);

    // K4: Busca las películas de un director ordenadas por año ascendente.
    List<Movie> findDistinctByDirectors_IdOrderByYearAsc(Integer directorId);

    // 5.3: Búsqueda avanzada de películas mediante varios filtros opcionales.
    @Query("""
            SELECT DISTINCT m
            FROM Movie m
            LEFT JOIN m.genres g
            WHERE (:title IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :title, '%')))
              AND (:genreId IS NULL OR g.id = :genreId)
              AND (:yearFrom IS NULL OR m.year >= :yearFrom)
              AND (:yearTo IS NULL OR m.year <= :yearTo)
              AND (:minRating IS NULL OR m.rating >= :minRating)
            ORDER BY m.rating DESC, m.name ASC
            """)
    List<Movie> searchMovies(
            @Param("title") String title,
            @Param("genreId") Integer genreId,
            @Param("yearFrom") Integer yearFrom,
            @Param("yearTo") Integer yearTo,
            @Param("minRating") Float minRating
    );
}

