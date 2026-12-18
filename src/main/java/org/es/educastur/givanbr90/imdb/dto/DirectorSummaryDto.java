package org.es.educastur.givanbr90.imdb.dto;

/**
 * DTO que contiene los datos básicos de un director.
 * Se utiliza para mostrar directores asociados a una película.
 */
public record DirectorSummaryDto(
        Integer id,
        String firstName,
        String lastName
) {
}
