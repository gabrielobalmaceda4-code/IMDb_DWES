package org.es.educastur.givanbr90.imdb.service;

import org.es.educastur.givanbr90.imdb.dto.DirectorDetailDto;
import org.es.educastur.givanbr90.imdb.dto.MovieSummaryDto;
import org.es.educastur.givanbr90.imdb.model.Director;
import org.es.educastur.givanbr90.imdb.repository.DirectorRepository;
import org.es.educastur.givanbr90.imdb.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación de DirectorService.
 * Consulta directores y construye sus fichas con su filmografía.
 */
@Service
public class DirectorServiceImpl implements DirectorService {

    // Repositorios necesarios para consultar directores y películas.
    private final DirectorRepository directorRepository;
    private final MovieRepository movieRepository;

    // Constructor para inyectar los repositorios.
    public DirectorServiceImpl(
            DirectorRepository directorRepository,
            MovieRepository movieRepository) {

        this.directorRepository = directorRepository;
        this.movieRepository = movieRepository;
    }

    /**
     * Obtiene la ficha de un director y sus películas.
     * Las películas se ordenan por año desde el repositorio.
     */
    @Override
    @Transactional(readOnly = true)
    public DirectorDetailDto findDetailById(Integer id) {

        // Buscamos el director y comprobamos que exista.
        Director director = directorRepository.findById(id)
                .orElseThrow(() ->
                        new NoEncontradoException("No existe el director " + id));

        // Consultamos las películas y las convertimos en DTO.
        List<MovieSummaryDto> movies = movieRepository
                .findByDirectorsIdOrderByYearAsc(id)
                .stream()
                .map(movie -> new MovieSummaryDto(
                        movie.getId(),
                        movie.getName(),
                        movie.getYear(),
                        movie.getRating(),
                        movie.getPosterUrl()
                ))
                .toList();

        // Construimos la ficha del director.
        return new DirectorDetailDto(
                director.getId(),
                director.getFirstName(),
                director.getLastName(),
                movies
        );
    }
}