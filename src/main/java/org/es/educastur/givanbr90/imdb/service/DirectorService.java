package org.es.educastur.givanbr90.imdb.service;

import org.es.educastur.givanbr90.imdb.dto.DirectorDetailDto;

/**
 * Interfaz que define las operaciones disponibles para trabajar con directores.
 */
public interface DirectorService {

    // Obtiene la ficha de un director y las películas que ha dirigido.
    DirectorDetailDto findDetailById(Integer id);
}
