package com.angelbarrios.incidencias.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataIncidenciaRepository extends JpaRepository<IncidenciaJpaEntity, Long> {
}