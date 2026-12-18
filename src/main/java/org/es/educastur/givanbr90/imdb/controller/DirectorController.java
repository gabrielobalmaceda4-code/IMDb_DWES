package org.es.educastur.givanbr90.imdb.controller;

import org.es.educastur.givanbr90.imdb.service.DirectorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Controlador encargado de gestionar las páginas de los directores.
 */
@Controller
public class DirectorController {

    // Servicio encargado de consultar la información de los directores.
    private final DirectorService directorService;

    // Constructor para inyectar el servicio de directores.
    public DirectorController(DirectorService directorService) {
        this.directorService = directorService;
    }

    /**
     * Muestra la información detallada de un director.
     */
    @GetMapping("/directors/{id}")
    public String detail(@PathVariable Integer id, Model model) {

        // Buscamos el director y añadimos sus datos al modelo.
        model.addAttribute("director", directorService.findDetailById(id));

        // Devolvemos la vista con los detalles del director.
        return "directors/detail";
    }
}