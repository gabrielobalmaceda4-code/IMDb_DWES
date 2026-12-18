package org.es.educastur.givanbr90.imdb.service;

import org.es.educastur.givanbr90.imdb.dto.MovieListDetailDto;
import org.es.educastur.givanbr90.imdb.dto.MovieSummaryDto;
import org.es.educastur.givanbr90.imdb.model.MovieList;
import org.es.educastur.givanbr90.imdb.repository.MovieListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación de MovieListService.
 * Consulta listas y construye su información con el propietario
 * y las películas incluidas.
 */
@Service
public class MovieListServiceImpl implements MovieListService {

    // Repositorio necesario para consultar las listas.
    private final MovieListRepository movieListRepository;

    // Constructor para inyectar el repositorio.
    public MovieListServiceImpl(MovieListRepository movieListRepository) {
        this.movieListRepository = movieListRepository;
    }

    /**
     * Obtiene una lista por su identificador.
     * Sus películas se ordenan por título desde el repositorio.
     */
    @Override
    @Transactional(readOnly = true)
    public MovieListDetailDto findDetailById(Long id) {

        // Buscamos la lista y comprobamos que exista.
        MovieList movieList = movieListRepository.findById(id)
                .orElseThrow(() ->
                        new NoEncontradoException("No existe la lista " + id));

        // Consultamos las películas y las convertimos en DTO.
        List<MovieSummaryDto> movies = movieListRepository
                .findMoviesByListIdOrderByNameAsc(id)
                .stream()
                .map(movie -> new MovieSummaryDto(
                        movie.getId(),
                        movie.getName(),
                        movie.getYear(),
                        movie.getRating(),
                        movie.getPosterUrl()
                ))
                .toList();

        // Obtenemos el nombre del propietario.
        String ownerUsername = movieList.getOwner() != null
                ? movieList.getOwner().getUsername()
                : null;

        // Construimos el DTO de la lista.
        return new MovieListDetailDto(
                movieList.getId(),
                movieList.getName(),
                movieList.getDescription(),
                movieList.getCreatedAt(),
                ownerUsername,
                movies
        );
    }
}