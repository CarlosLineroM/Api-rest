package com.todoapp.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "todos")
@Schema(description = "Tarea de la lista de pendientes")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único generado automáticamente", example = "1")
    private Long id;

    @NotBlank(message = "El título no puede estar vacío")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    @Column(nullable = false)
    @Schema(description = "Título de la tarea", example = "Estudiar Spring Boot")
    private String titulo;

    @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
    @Schema(description = "Descripción detallada de la tarea")
    private String descripcion;

    @Column(nullable = false)
    @Schema(description = "Indica si la tarea está completada")
    private boolean completado = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(description = "Prioridad de la tarea", example = "ALTA")
    private Prioridad prioridad = Prioridad.MEDIA;

    @Schema(description = "Fecha límite para completar la tarea", example = "2024-12-31")
    private LocalDate fechaLimite;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public boolean isCompletado() { return completado; }
    public void setCompletado(boolean completado) { this.completado = completado; }

    public Prioridad getPrioridad() { return prioridad; }
    public void setPrioridad(Prioridad prioridad) { this.prioridad = prioridad; }

    public LocalDate getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDate fechaLimite) { this.fechaLimite = fechaLimite; }
}
