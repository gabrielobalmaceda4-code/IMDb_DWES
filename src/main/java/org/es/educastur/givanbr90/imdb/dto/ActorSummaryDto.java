package org.es.educastur.givanbr90.imdb.dto;

/**
 * DTO que contiene los datos básicos de un actor.
 * Se utiliza para mostrar actores en el reparto de una película.
 */
public record ActorSummaryDto(
        Integer id,
        String firstName,
        String lastName
) {
}
