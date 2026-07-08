package com.angelbarrios.incidencias.domain.port.in;

import com.angelbarrios.incidencias.domain.model.EstadoIncidencia;
import com.angelbarrios.incidencias.domain.model.Incidencia;
import com.angelbarrios.incidencias.domain.model.Prioridad;

import java.util.List;

public interface GestionarIncidenciasUseCase {

    Incidencia crearIncidencia(String titulo, String descripcion, Prioridad prioridad);

    List<Incidencia> obtenerIncidencias();

    Incidencia obtenerIncidenciaPorId(Long id);

    Incidencia actualizarIncidencia(Long id, String titulo, String descripcion, Prioridad prioridad);

    Incidencia cambiarEstado(Long id, EstadoIncidencia nuevoEstado);

    void eliminarIncidencia(Long id);
}