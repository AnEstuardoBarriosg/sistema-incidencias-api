package com.angelbarrios.incidencias.domain.port.out;

import com.angelbarrios.incidencias.domain.model.Incidencia;

import java.util.List;
import java.util.Optional;

public interface IncidenciaRepositoryPort {

    Incidencia guardar(Incidencia incidencia);

    List<Incidencia> buscarTodas();

    Optional<Incidencia> buscarPorId(Long id);

    boolean existePorId(Long id);

    void eliminarPorId(Long id);
}