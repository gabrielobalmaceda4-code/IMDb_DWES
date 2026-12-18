package org.es.educastur.givanbr90.imdb.service;

import org.es.educastur.givanbr90.imdb.dto.MovieListDetailDto;

/**
 * Interfaz que define las operaciones disponibles para consultar listas de películas.
 */
public interface MovieListService {

    // Obtiene una lista por su identificador, incluyendo su propietario y películas.
    MovieListDetailDto findDetailById(Long id);
}
