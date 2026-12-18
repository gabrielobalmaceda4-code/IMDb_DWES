package org.es.educastur.givanbr90.imdb.dto;

/**
 * DTO que contiene los datos básicos de una película.
 * Se utiliza para mostrar películas en rankings y listados.
 */
public record MovieSummaryDto(
        Integer id,
        String name,
        Integer year,
        Float rating,
        String posterUrl
) {
}
