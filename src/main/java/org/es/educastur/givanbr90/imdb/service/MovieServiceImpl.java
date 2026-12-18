package org.es.educastur.givanbr90.imdb.service;

import org.es.educastur.givanbr90.imdb.dto.CommentDto;
import org.es.educastur.givanbr90.imdb.dto.DirectorSummaryDto;
import org.es.educastur.givanbr90.imdb.dto.MovieDetailDto;
import org.es.educastur.givanbr90.imdb.dto.MovieSummaryDto;
import org.es.educastur.givanbr90.imdb.dto.RoleDto;
import org.es.educastur.givanbr90.imdb.model.Comment;
import org.es.educastur.givanbr90.imdb.model.Director;
import org.es.educastur.givanbr90.imdb.model.Movie;
import org.es.educastur.givanbr90.imdb.model.Role;
import org.es.educastur.givanbr90.imdb.model.User;
import org.es.educastur.givanbr90.imdb.repository.CommentRepository;
import org.es.educastur.givanbr90.imdb.repository.GenreRepository;
import org.es.educastur.givanbr90.imdb.repository.MovieRepository;
import org.es.educastur.givanbr90.imdb.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación de MovieService.
 * Se encarga de consultar las películas y transformar sus entidades
 * en DTO para que los controladores no accedan directamente al modelo JPA.
 */
@Service
public class MovieServiceImpl implements MovieService {

    // Repositorios necesarios para consultar la información de las películas.
    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final RoleRepository roleRepository;
    private final CommentRepository commentRepository;

    /**
     * Constructor para inyectar los repositorios necesarios.
     */
    public MovieServiceImpl(
            MovieRepository movieRepository,
            GenreRepository genreRepository,
            RoleRepository roleRepository,
            CommentRepository commentRepository) {

        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.roleRepository = roleRepository;
        this.commentRepository = commentRepository;
    }

    /**
     * Obtiene las diez películas mejor valoradas.
     * Las películas sin valoración quedan excluidas y los empates
     * se ordenan alfabéticamente por título desde el repositorio.
     */
    @Override
    @Transactional(readOnly = true)
    public List<MovieSummaryDto> findTop10() {

        return movieRepository.findTop10ByRatingIsNotNullOrderByRatingDescNameAsc()
                .stream()
                .map(movie -> new MovieSummaryDto(
                        movie.getId(),
                        movie.getName(),
                        movie.getYear(),
                        movie.getRating(),
                        movie.getPosterUrl()
                ))
                .toList();
    }

    /**
     * Obtiene la ficha completa de una película.
     * También consulta sus géneros, directores, reparto y comentarios
     * mientras la transacción permanece abierta.
     */
    @Override
    @Transactional(readOnly = true)
    public MovieDetailDto findDetailById(Integer id) {

        // Buscamos la película y lanzamos una excepción si no existe.
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() ->
                        new NoEncontradoException("No existe la película " + id));

        // Obtenemos los géneros ordenados por nombre.
        List<String> genres = genreRepository
                .findByMoviesIdOrderByNameAsc(id)
                .stream()
                .map(genre -> genre.getName())
                .toList();

        // Transformamos los directores en DTO.
        List<DirectorSummaryDto> directors = movie.getDirectors()
                .stream()
                .map(director -> new DirectorSummaryDto(
                        director.getId(),
                        director.getFirstName(),
                        director.getLastName()
                ))
                .toList();

        // Obtenemos el reparto ordenado por apellidos y nombre del actor.
        List<RoleDto> cast = roleRepository
                .findByMovie_IdOrderByActor_LastNameAscActor_FirstNameAsc(id)
                .stream()
                .map(role -> new RoleDto(
                        role.getActor().getId(),
                        role.getActor().getFirstName(),
                        role.getActor().getLastName(),
                        role.getCharacterName()
                ))
                .toList();

        // Obtenemos los comentarios ordenados del más reciente al más antiguo.
        List<CommentDto> comments = commentRepository
                .findByMovieIdOrderByCreatedAtDesc(id)
                .stream()
                .map(this::convertCommentToDto)
                .toList();

        // Construimos el DTO con toda la información de la película.
        return new MovieDetailDto(
                movie.getId(),
                movie.getName(),
                movie.getYear(),
                movie.getRating(),
                movie.getPosterUrl(),
                genres,
                directors,
                cast,
                comments
        );
    }

    /**
     * Convierte un comentario en CommentDto.
     * Si el autor está dado de baja, muestra un texto identificativo.
     */
    private CommentDto convertCommentToDto(Comment comment) {

        User author = comment.getAuthor();

        String authorUsername = author != null && author.isActive()
                ? author.getUsername()
                : "Usuario dado de baja";

        return new CommentDto(
                comment.getId(),
                comment.getText(),
                authorUsername,
                comment.getCreatedAt(),
                comment.getUpdatedAt() != null
        );
    }
}
