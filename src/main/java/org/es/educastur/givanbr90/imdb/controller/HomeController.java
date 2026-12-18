package org.es.educastur.givanbr90.imdb.controller;

import org.es.educastur.givanbr90.imdb.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador encargado de gestionar la página principal.
 */
@Controller
public class HomeController {

    // Servicio encargado de consultar las películas.
    private final MovieService movieService;

    // Constructor para inyectar el servicio.
    public HomeController(MovieService movieService) {
        this.movieService = movieService;
    }

    /**
     * Muestra las diez películas mejor valoradas en la página principal.
     */
    @GetMapping("/")
    public String index(Model model) {

        // Añadimos al modelo las películas del ranking.
        model.addAttribute("movies", movieService.findTop10());

        // Devolvemos la vista principal.
        return "index";
    }
}
