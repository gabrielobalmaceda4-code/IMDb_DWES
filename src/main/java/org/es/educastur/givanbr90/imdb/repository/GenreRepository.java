package org.es.educastur.givanbr90.imdb.repository;

import org.es.educastur.givanbr90.imdb.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para consultar y gestionar los géneros
  */
public interface GenreRepository extends JpaRepository<Genre, Integer> {

    // Busca los géneros asociados a una película concreta, ordenados alfabéticamente por nombre.
    List<Genre> findByMoviesIdOrderByNameAsc(Integer movieId);
}