package org.es.educastur.givanbr90.imdb.service;

import org.es.educastur.givanbr90.imdb.dto.ActorDetailDto;
import org.es.educastur.givanbr90.imdb.dto.ActorMovieDto;
import org.es.educastur.givanbr90.imdb.model.Actor;
import org.es.educastur.givanbr90.imdb.repository.ActorRepository;
import org.es.educastur.givanbr90.imdb.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación de ActorService.
 * Consulta los actores y construye sus fichas con su filmografía.
 */
@Service
public class ActorServiceImpl implements ActorService {

    // Repositorios necesarios para consultar actores y sus papeles.
    private final ActorRepository actorRepository;
    private final RoleRepository roleRepository;

    // Constructor para inyectar los repositorios.
    public ActorServiceImpl(
            ActorRepository actorRepository,
            RoleRepository roleRepository) {

        this.actorRepository = actorRepository;
        this.roleRepository = roleRepository;
    }

    /**
     * Obtiene la ficha de un actor y sus películas.
     * La filmografía se ordena por año desde el repositorio.
     */
    @Override
    @Transactional(readOnly = true)
    public ActorDetailDto findDetailById(Integer id) {

        // Buscamos el actor y comprobamos que exista.
        Actor actor = actorRepository.findById(id)
                .orElseThrow(() ->
                        new NoEncontradoException("No existe el actor " + id));

        // Consultamos sus papeles y convertimos los resultados en DTO.
        List<ActorMovieDto> movies = roleRepository
                .findByActor_IdOrderByMovie_YearAscMovie_NameAsc(id)
                .stream()
                .map(role -> new ActorMovieDto(
                        role.getMovie().getId(),
                        role.getMovie().getName(),
                        role.getMovie().getYear(),
                        role.getCharacterName()
                ))
                .toList();

        // Construimos la ficha del actor.
        return new ActorDetailDto(
                actor.getId(),
                actor.getFirstName(),
                actor.getLastName(),
                actor.getGender() != null ? actor.getGender().toString() : null,
                movies
        );
    }
}