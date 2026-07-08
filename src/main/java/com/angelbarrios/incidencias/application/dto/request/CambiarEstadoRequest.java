package com.angelbarrios.incidencias.application.dto.request;

import com.angelbarrios.incidencias.domain.model.EstadoIncidencia;
import jakarta.validation.constraints.NotNull;

public record CambiarEstadoRequest(

        @NotNull(message = "El nuevo estado de la incidencia es obligatorio.") EstadoIncidencia estado) {
}