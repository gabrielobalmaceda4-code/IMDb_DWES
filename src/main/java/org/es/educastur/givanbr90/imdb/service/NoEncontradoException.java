package org.es.educastur.givanbr90.imdb.service;

/**
 * Excepción utilizada cuando no se encuentra un recurso solicitado.
 */
public class NoEncontradoException extends RuntimeException {

    public NoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
