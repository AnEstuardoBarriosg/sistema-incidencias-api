package com.angelbarrios.incidencias.infrastructure.adapter.out.persistence;

import com.angelbarrios.incidencias.domain.model.Incidencia;
import com.angelbarrios.incidencias.domain.port.out.IncidenciaRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class IncidenciaPersistenceAdapter implements IncidenciaRepositoryPort {

    private final SpringDataIncidenciaRepository springDataIncidenciaRepository;

    public IncidenciaPersistenceAdapter(SpringDataIncidenciaRepository springDataIncidenciaRepository) {
        this.springDataIncidenciaRepository = springDataIncidenciaRepository;
    }

    @Override
    public Incidencia guardar(Incidencia incidencia) {
        IncidenciaJpaEntity entity = IncidenciaPersistenceMapper.toEntity(incidencia);
        IncidenciaJpaEntity entityGuardada = springDataIncidenciaRepository.save(entity);

        return IncidenciaPersistenceMapper.toDomain(entityGuardada);
    }

    @Override
    public List<Incidencia> buscarTodas() {
        return springDataIncidenciaRepository.findAll()
                .stream()
                .map(IncidenciaPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Incidencia> buscarPorId(Long id) {
        return springDataIncidenciaRepository.findById(id)
                .map(IncidenciaPersistenceMapper::toDomain);
    }

    @Override
    public boolean existePorId(Long id) {
        return springDataIncidenciaRepository.existsById(id);
    }

    @Override
    public void eliminarPorId(Long id) {
        springDataIncidenciaRepository.deleteById(id);
    }
}