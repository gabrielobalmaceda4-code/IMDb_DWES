
package org.es.educastur.givanbr90.imdb.controller;

import org.es.educastur.givanbr90.imdb.service.MovieListService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Controlador encargado de gestionar las páginas de las listas de películas.
 */
@Controller
public class MovieListController {

    // Servicio encargado de consultar la información de las listas.
    private final MovieListService movieListService;

    // Constructor para inyectar el servicio de listas.
    public MovieListController(MovieListService movieListService) {
        this.movieListService = movieListService;
    }

    /**
     * Muestra la información detallada de una lista de películas.
     */
    @GetMapping("/lists/{id}")
    public String detail(@PathVariable Long id, Model model) {

        // Buscamos la lista y añadimos sus datos al modelo.
        model.addAttribute("list", movieListService.findDetailById(id));

        // Devolvemos la vista con los detalles de la lista.
        return "lists/detail";
    }
}

