package org.es.educastur.givanbr90.imdb.dto;

/**
 * DTO que contiene la información de una película
 * dentro de la filmografía de un actor.
 */
public record ActorMovieDto(
        Integer movieId,
        String name,
        Integer year,
        String characterName
) {
}
