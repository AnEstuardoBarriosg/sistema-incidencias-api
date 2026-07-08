package com.angelbarrios.incidencias.application.mapper;

import com.angelbarrios.incidencias.application.dto.response.IncidenciaResponse;
import com.angelbarrios.incidencias.domain.model.Incidencia;

import java.util.List;

public class IncidenciaMapper {

    private IncidenciaMapper() {
        // Constructor privado para evitar instanciar esta clase.
    }

    public static IncidenciaResponse toResponse(Incidencia incidencia) {
        return new IncidenciaResponse(
                incidencia.getId(),
                incidencia.getTitulo(),
                incidencia.getDescripcion(),
                incidencia.getPrioridad(),
                incidencia.getEstado(),
                incidencia.getFechaCreacion(),
                incidencia.getFechaActualizacion());
    }

    public static List<IncidenciaResponse> toResponseList(List<Incidencia> incidencias) {
        return incidencias.stream()
                .map(IncidenciaMapper::toResponse)
                .toList();
    }
}