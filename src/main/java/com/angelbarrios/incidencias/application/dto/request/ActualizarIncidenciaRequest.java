package com.angelbarrios.incidencias.application.dto.request;

import com.angelbarrios.incidencias.domain.model.Prioridad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ActualizarIncidenciaRequest(

        @NotBlank(message = "El título de la incidencia es obligatorio.") @Size(max = 100, message = "El título no puede superar los 100 caracteres.") String titulo,

        @NotBlank(message = "La descripción de la incidencia es obligatoria.") @Size(max = 500, message = "La descripción no puede superar los 500 caracteres.") String descripcion,

        @NotNull(message = "La prioridad de la incidencia es obligatoria.") Prioridad prioridad) {
}