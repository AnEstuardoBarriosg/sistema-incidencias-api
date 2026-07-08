package com.angelbarrios.incidencias.application.usecase;

import com.angelbarrios.incidencias.domain.exception.IncidenciaNoEncontradaException;
import com.angelbarrios.incidencias.domain.model.EstadoIncidencia;
import com.angelbarrios.incidencias.domain.model.Incidencia;
import com.angelbarrios.incidencias.domain.model.Prioridad;
import com.angelbarrios.incidencias.domain.port.in.GestionarIncidenciasUseCase;
import com.angelbarrios.incidencias.domain.port.out.IncidenciaRepositoryPort;

import java.util.List;

public class GestionarIncidenciasService implements GestionarIncidenciasUseCase {

    private final IncidenciaRepositoryPort incidenciaRepositoryPort;

    public GestionarIncidenciasService(IncidenciaRepositoryPort incidenciaRepositoryPort) {
        this.incidenciaRepositoryPort = incidenciaRepositoryPort;
    }

    @Override
    public Incidencia crearIncidencia(String titulo, String descripcion, Prioridad prioridad) {
        Incidencia incidencia = Incidencia.crear(titulo, descripcion, prioridad);
        return incidenciaRepositoryPort.guardar(incidencia);
    }

    @Override
    public List<Incidencia> obtenerIncidencias() {
        return incidenciaRepositoryPort.buscarTodas();
    }

    @Override
    public Incidencia obtenerIncidenciaPorId(Long id) {
        validarId(id);

        return incidenciaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new IncidenciaNoEncontradaException(id));
    }

    @Override
    public Incidencia actualizarIncidencia(Long id, String titulo, String descripcion, Prioridad prioridad) {
        validarId(id);

        Incidencia incidencia = incidenciaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new IncidenciaNoEncontradaException(id));

        incidencia.actualizarDatos(titulo, descripcion, prioridad);

        return incidenciaRepositoryPort.guardar(incidencia);
    }

    @Override
    public Incidencia cambiarEstado(Long id, EstadoIncidencia nuevoEstado) {
        validarId(id);

        Incidencia incidencia = incidenciaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new IncidenciaNoEncontradaException(id));

        incidencia.cambiarEstado(nuevoEstado);

        return incidenciaRepositoryPort.guardar(incidencia);
    }

    @Override
    public void eliminarIncidencia(Long id) {
        validarId(id);

        if (!incidenciaRepositoryPort.existePorId(id)) {
            throw new IncidenciaNoEncontradaException(id);
        }

        incidenciaRepositoryPort.eliminarPorId(id);
    }

    private void validarId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El ID de la incidencia debe ser válido.");
        }
    }
}