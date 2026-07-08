package com.angelbarrios.incidencias.infrastructure.adapter.out.persistence;

import com.angelbarrios.incidencias.domain.model.Incidencia;

public class IncidenciaPersistenceMapper {

    private IncidenciaPersistenceMapper() {
    }

    public static IncidenciaJpaEntity toEntity(Incidencia incidencia) {
        return new IncidenciaJpaEntity(
                incidencia.getId(),
                incidencia.getTitulo(),
                incidencia.getDescripcion(),
                incidencia.getPrioridad(),
                incidencia.getEstado(),
                incidencia.getFechaCreacion(),
                incidencia.getFechaActualizacion());
    }

    public static Incidencia toDomain(IncidenciaJpaEntity entity) {
        return new Incidencia(
                entity.getId(),
                entity.getTitulo(),
                entity.getDescripcion(),
                entity.getPrioridad(),
                entity.getEstado(),
                entity.getFechaCreacion(),
                entity.getFechaActualizacion());
    }
}