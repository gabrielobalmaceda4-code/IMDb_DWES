package org.es.educastur.givanbr90.imdb.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO que contiene la información detallada de una lista de películas.
 * Incluye los datos de su propietario y las películas guardadas.
 */
public record MovieListDetailDto(
        Long id,
        String name,
        String description,
        LocalDateTime createdAt,
        String ownerUsername,
        List<MovieSummaryDto> movies
) {
}
