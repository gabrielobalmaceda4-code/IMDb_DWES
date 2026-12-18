package org.es.educastur.givanbr90.imdb.controller;

import org.es.educastur.givanbr90.imdb.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Controlador encargado de gestionar las páginas de las películas.
 */
@Controller
public class MovieController {

    // Servicio encargado de consultar la información de las películas.
    private final MovieService movieService;

    // Constructor para inyectar el servicio de películas.
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    /**
     * Muestra la información detallada de una película.
     */
    @GetMapping("/movies/{id}")
    public String detail(@PathVariable Integer id, Model model) {

        // Buscamos la película y añadimos sus datos al modelo.
        model.addAttribute("movie", movieService.findDetailById(id));

        // Devolvemos la vista con los detalles de la película.
        return "movies/detail";
    }
}
