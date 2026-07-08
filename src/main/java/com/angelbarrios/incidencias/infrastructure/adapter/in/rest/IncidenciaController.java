package com.angelbarrios.incidencias.infrastructure.adapter.in.rest;

import com.angelbarrios.incidencias.application.dto.request.ActualizarIncidenciaRequest;
import com.angelbarrios.incidencias.application.dto.request.CambiarEstadoRequest;
import com.angelbarrios.incidencias.application.dto.request.CrearIncidenciaRequest;
import com.angelbarrios.incidencias.application.dto.response.IncidenciaResponse;
import com.angelbarrios.incidencias.application.mapper.IncidenciaMapper;
import com.angelbarrios.incidencias.domain.model.Incidencia;
import com.angelbarrios.incidencias.domain.port.in.GestionarIncidenciasUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/api/incidencias")
@Tag(name = "Incidencias", description = "Operaciones para la gestión de incidencias")
public class IncidenciaController {

    private final GestionarIncidenciasUseCase gestionarIncidenciasUseCase;

    public IncidenciaController(GestionarIncidenciasUseCase gestionarIncidenciasUseCase) {
        this.gestionarIncidenciasUseCase = gestionarIncidenciasUseCase;
    }

    @Operation(summary = "Crear una nueva incidencia")
    @PostMapping
    public ResponseEntity<IncidenciaResponse> crearIncidencia(
            @Valid @RequestBody CrearIncidenciaRequest request) {
        Incidencia incidenciaCreada = gestionarIncidenciasUseCase.crearIncidencia(
                request.titulo(),
                request.descripcion(),
                request.prioridad());

        IncidenciaResponse response = IncidenciaMapper.toResponse(incidenciaCreada);

        URI location = URI.create("/api/incidencias/" + response.id());

        return ResponseEntity.created(location).body(response);
    }

    @Operation(summary = "Obtener todas las incidencias")
    @GetMapping
    public ResponseEntity<List<IncidenciaResponse>> obtenerIncidencias() {
        List<Incidencia> incidencias = gestionarIncidenciasUseCase.obtenerIncidencias();

        return ResponseEntity.ok(
                IncidenciaMapper.toResponseList(incidencias));
    }

    @Operation(summary = "Obtener una incidencia por ID")
    @GetMapping("/{id}")
    public ResponseEntity<IncidenciaResponse> obtenerIncidenciaPorId(
            @PathVariable Long id) {
        Incidencia incidencia = gestionarIncidenciasUseCase.obtenerIncidenciaPorId(id);

        return ResponseEntity.ok(
                IncidenciaMapper.toResponse(incidencia));
    }

    @Operation(summary = "Actualizar una incidencia existente")
    @PutMapping("/{id}")
    public ResponseEntity<IncidenciaResponse> actualizarIncidencia(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarIncidenciaRequest request) {
        Incidencia incidenciaActualizada = gestionarIncidenciasUseCase.actualizarIncidencia(
                id,
                request.titulo(),
                request.descripcion(),
                request.prioridad());

        return ResponseEntity.ok(
                IncidenciaMapper.toResponse(incidenciaActualizada));
    }

    @Operation(summary = "Cambiar el estado de una incidencia")
    @PatchMapping("/{id}/estado")
    public ResponseEntity<IncidenciaResponse> cambiarEstado(
            @PathVariable Long id,
            @Valid @RequestBody CambiarEstadoRequest request) {
        Incidencia incidenciaActualizada = gestionarIncidenciasUseCase.cambiarEstado(
                id,
                request.estado());

        return ResponseEntity.ok(
                IncidenciaMapper.toResponse(incidenciaActualizada));
    }

    @Operation(summary = "Eliminar una incidencia")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarIncidencia(
            @PathVariable Long id) {
        gestionarIncidenciasUseCase.eliminarIncidencia(id);

        return ResponseEntity.noContent().build();
    }
}