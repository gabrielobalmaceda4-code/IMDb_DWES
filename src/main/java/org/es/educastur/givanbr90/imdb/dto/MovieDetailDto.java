package org.es.educastur.givanbr90.imdb.dto;

import java.util.List;

/**
 * DTO que contiene toda la información necesaria para mostrar
 * la ficha detallada de una película.
 */
public record MovieDetailDto(
        Integer id,
        String name,
        Integer year,
        Float rating,
        String posterUrl,
        List<String> genres,
        List<DirectorSummaryDto> directors,
        List<RoleDto> cast,
        List<CommentDto> comments
) {
}
