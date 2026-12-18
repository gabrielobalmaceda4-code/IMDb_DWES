package org.es.educastur.givanbr90.imdb.dto;

/**
 * DTO que contiene la información de un papel dentro de una película.
 * Relaciona al actor con el personaje que interpreta.
 */
public record RoleDto(
        Integer actorId,
        String firstName,
        String lastName,
        String characterName
) {
}
