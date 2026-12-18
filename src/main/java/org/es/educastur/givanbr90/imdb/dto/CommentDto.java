package org.es.educastur.givanbr90.imdb.dto;

import java.time.LocalDateTime;

/**
 * DTO que contiene la información de un comentario.
 * Incluye los datos del autor y permite identificar comentarios editados.
 */
public record CommentDto(
        Long id,
        String text,
        String authorUsername,
        LocalDateTime createdAt,
        boolean edited
) {
}
