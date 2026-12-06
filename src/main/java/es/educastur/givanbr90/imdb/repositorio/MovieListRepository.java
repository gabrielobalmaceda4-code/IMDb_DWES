package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.MovieList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repositorio para consultar y gestionar las listas de películas
public interface MovieListRepository extends JpaRepository<MovieList, Long> {

    // 5.3c: Obtiene las listas de un usuario
    // Ordenadas desde la más reciente hasta la más antigua
    List<MovieList> findByUserIdOrderByCreatedAtDesc(Long userId);

    // Comprueba si un usuario ya tiene una lista con ese nombre
    // Ignora las diferencias entre mayúsculas y minúsculas
    boolean existsByUserIdAndNameIgnoreCase(Long userId, String name);

    // Elimina todas las listas pertenecientes a un usuario
    void deleteByUserId(Long userId);
}