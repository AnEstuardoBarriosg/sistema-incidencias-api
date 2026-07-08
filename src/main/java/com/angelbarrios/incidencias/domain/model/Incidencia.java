package com.angelbarrios.incidencias.domain.model;

import java.time.LocalDateTime;

public class Incidencia {
    private Long id;
    private String titulo;
    private String descripcion;
    private Prioridad prioridad;
    private EstadoIncidencia estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    public Incidencia(
            Long id,
            String titulo,
            String descripcion,
            Prioridad prioridad,
            EstadoIncidencia estado,
            LocalDateTime fechaCreacion,
            LocalDateTime fechaActualizacion
    ) {
        validarTitulo(titulo);
        validarDescripcion(descripcion);
        validarPrioridad(prioridad);
        validarEstado(estado);

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
    }

    public static Incidencia crear(String titulo, String descripcion, Prioridad prioridad) {
        LocalDateTime ahora = LocalDateTime.now();

        return new Incidencia(
                null,
                titulo,
                descripcion,
                prioridad,
                EstadoIncidencia.ABIERTA,
                ahora,
                ahora
        );
    }

    public void actualizarDatos(String titulo, String descripcion, Prioridad prioridad) {
        validarTitulo(titulo);
        validarDescripcion(descripcion);
        validarPrioridad(prioridad);

        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fechaActualizacion = LocalDateTime.now();
    }

    public void cambiarEstado(EstadoIncidencia nuevoEstado) {
        validarEstado(nuevoEstado);

        if (this.estado == EstadoIncidencia.CERRADA) {
            throw new IllegalStateException("No se puede cambiar el estado de una incidencia cerrada.");
        }

        if (nuevoEstado == EstadoIncidencia.CERRADA && this.estado != EstadoIncidencia.RESUELTA) {
            throw new IllegalStateException("Una incidencia solo puede cerrarse si está resuelta.");
        }

        this.estado = nuevoEstado;
        this.fechaActualizacion = LocalDateTime.now();
    }

    private void validarTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la incidencia es obligatorio.");
        }

        if (titulo.length() > 100) {
            throw new IllegalArgumentException("El título no puede superar los 100 caracteres.");
        }
    }

    private void validarDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción de la incidencia es obligatoria.");
        }

        if (descripcion.length() > 500) {
            throw new IllegalArgumentException("La descripción no puede superar los 500 caracteres.");
        }
    }

    private void validarPrioridad(Prioridad prioridad) {
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad de la incidencia es obligatoria.");
        }
    }

    private void validarEstado(EstadoIncidencia estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado de la incidencia es obligatorio.");
        }
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public EstadoIncidencia getEstado() {
        return estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }
}
