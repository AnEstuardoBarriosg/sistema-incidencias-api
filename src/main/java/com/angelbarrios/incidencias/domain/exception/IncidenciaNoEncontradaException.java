package com.angelbarrios.incidencias.domain.exception;

public class IncidenciaNoEncontradaException extends RuntimeException {

    public IncidenciaNoEncontradaException(Long id) {
        super("No se encontró la incidencia con ID: " + id);
    }
}