package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

// Repositorio para consultar y gestionar las películas
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    // 5.1a: Obtiene las 10 películas mejor valoradas
    // En caso de empate, ordena los nombres alfabéticamente
    List<Movie> findTop10ByOrderByRatingDescNameAsc();

    // 5.1b: Busca películas cuyo título contenga el texto indicado
    // Ignora mayúsculas y minúsculas y ordena por nombre
    List<Movie> findByNameContainingIgnoreCaseOrderByNameAsc(String name);

    // 5.1c: Busca películas pertenecientes a un género por su nombre
    // Ordena los resultados por valoración descendente
    List<Movie> findByGenresNameIgnoreCaseOrderByRatingDesc(String genreName);

    // 5.1d: Busca películas aplicando únicamente los filtros recibidos
    // Los parámetros null hacen que el filtro correspondiente no se aplique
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
