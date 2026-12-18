package org.es.educastur.givanbr90.imdb.repository;

import org.es.educastur.givanbr90.imdb.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio para consultar y gestionar los comentarios.
 */
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Busca los comentarios de una película concreta,
    // ordenados desde el más reciente hasta el más antiguo.
    List<Comment> findByMovieIdOrderByCreatedAtDesc(Integer movieId);

    // Elimina todos los comentarios pertenecientes a un usuario concreto.
    void deleteByAuthorId(Long userId);

}

