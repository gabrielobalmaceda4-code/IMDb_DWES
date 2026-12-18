package org.es.educastur.givanbr90.imdb.dto;

import java.util.List;

/**
 * DTO que contiene la información detallada de un actor.
 * Incluye sus datos personales y las películas en las que ha participado.
 */
public record ActorDetailDto(
        Integer id,
        String firstName,
        String lastName,
        String gender,
        List<ActorMovieDto> movies
) {
}
