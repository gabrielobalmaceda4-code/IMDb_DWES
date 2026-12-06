package es.educastur.givanbr90.imdb.repositorio;

import es.educastur.givanbr90.imdb.modelo.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repositorio para consultar y gestionar los comentarios
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // 5.3b: Obtiene los comentarios de una película
    // Ordenados desde el más reciente hasta el más antiguo
    List<Comment> findByMovieIdOrderByCreatedAtDesc(Integer movieId);

    // Elimina todos los comentarios pertenecientes a un usuario
    void deleteByUserId(Long userId);
}
