package org.es.educastur.givanbr90.imdb.controller;

import org.es.educastur.givanbr90.imdb.service.NoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Manejador global encargado de gestionar los errores de la aplicación.
 */
@ControllerAdvice
public class ManejadorErrores {

    /**
     * Gestiona los errores cuando no se encuentra un recurso solicitado.
     */
    @ExceptionHandler(NoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String noEncontrado(NoEncontradoException excepcion, Model model) {

        // Añadimos el mensaje de error para mostrarlo en la página 404.
        model.addAttribute("mensaje", excepcion.getMessage());

        // Devolvemos la plantilla personalizada de error 404.
        return "error/404";
    }

    /**
     * Gestiona los errores cuando un parámetro de la URL tiene un formato incorrecto.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String tipoParametroIncorrecto(Model model) {

        // Añadimos un mensaje genérico sin mostrar detalles técnicos.
        model.addAttribute("mensaje", "El parámetro indicado no tiene un formato válido.");

        // Devolvemos la plantilla personalizada de error 400.
        return "error/400";
    }
}