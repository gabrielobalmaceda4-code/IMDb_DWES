package org.es.educastur.givanbr90.imdb.dto;

import java.util.List;

/**
 * DTO que contiene la información detallada de un director.
 * Incluye sus datos personales y su filmografía.
 */
public record DirectorDetailDto(
        Integer id,
        String firstName,
        String lastName,
        List<MovieSummaryDto> movies
) {
}
