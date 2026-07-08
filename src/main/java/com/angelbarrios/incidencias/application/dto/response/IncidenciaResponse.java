package com.angelbarrios.incidencias.application.dto.response;

import com.angelbarrios.incidencias.domain.model.EstadoIncidencia;
import com.angelbarrios.incidencias.domain.model.Prioridad;

import java.time.LocalDateTime;

public record IncidenciaResponse(
        Long id,
        String titulo,
        String descripcion,
        Prioridad prioridad,
        EstadoIncidencia estado,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaActualizacion) {
}