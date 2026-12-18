package org.es.educastur.givanbr90.imdb.service;

import org.es.educastur.givanbr90.imdb.dto.ActorDetailDto;

/**
 * Interfaz que define las operaciones disponibles para trabajar con actores.
 */
public interface ActorService {

    // Obtiene la ficha de un actor y su filmografía a partir de su identificador.
    ActorDetailDto findDetailById(Integer id);
}
