package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

// Repositorio para consultar y gestionar los géneros
public interface GenreRepository extends JpaRepository<Genre, Integer> {

    // Busca un género por su nombre sin distinguir mayúsculas y minúsculas
    Optional<Genre> findByNameIgnoreCase(String name);

    // Consulta SQL nativa: cuenta cuántas películas pertenecen a cada género
    @Query(value = """
            SELECT g.name, COUNT(mg.movie_id) AS total
            FROM genres g
            LEFT JOIN movies_genres mg ON mg.genre_id = g.id
            GROUP BY g.id, g.name
            ORDER BY total DESC, g.name ASC
            """, nativeQuery = true)
    List<Object[]> countMoviesByGenreNative();
}