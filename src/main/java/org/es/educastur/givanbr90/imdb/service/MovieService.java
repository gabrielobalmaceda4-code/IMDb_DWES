package org.es.educastur.givanbr90.imdb.service;

import org.es.educastur.givanbr90.imdb.dto.MovieDetailDto;
import org.es.educastur.givanbr90.imdb.dto.MovieSummaryDto;

import java.util.List;

/**
 * Interfaz que define las operaciones disponibles para trabajar con películas.
 */
public interface MovieService {

    // Obtiene las 10 películas mejor valoradas para el ranking principal.
    List<MovieSummaryDto> findTop10();

    // Obtiene toda la información necesaria para mostrar la ficha de una película.
    MovieDetailDto findDetailById(Integer id);
}