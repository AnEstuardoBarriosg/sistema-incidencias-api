package com.angelbarrios.incidencias.infrastructure.config;

import com.angelbarrios.incidencias.application.usecase.GestionarIncidenciasService;
import com.angelbarrios.incidencias.domain.port.in.GestionarIncidenciasUseCase;
import com.angelbarrios.incidencias.domain.port.out.IncidenciaRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public GestionarIncidenciasUseCase gestionarIncidenciasUseCase(
            IncidenciaRepositoryPort incidenciaRepositoryPort) {
        return new GestionarIncidenciasService(incidenciaRepositoryPort);
    }
}