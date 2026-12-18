package org.es.educastur.givanbr90.imdb.controller;

import org.es.educastur.givanbr90.imdb.service.ActorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Controlador encargado de gestionar las páginas de los actores.
 */
@Controller
public class ActorController {

    // Servicio encargado de consultar la información de los actores.
    private final ActorService actorService;

    // Constructor para inyectar el servicio de actores.
    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    /**
     * Muestra la información detallada de un actor.
     */
    @GetMapping("/actors/{id}")
    public String detail(@PathVariable Integer id, Model model) {

        // Buscamos el actor y añadimos sus datos al modelo.
        model.addAttribute("actor", actorService.findDetailById(id));

        // Devolvemos la vista con los detalles del actor.
        return "actors/detail";
    }
}
