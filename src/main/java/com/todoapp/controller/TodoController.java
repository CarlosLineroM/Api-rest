package com.todoapp.controller;

import com.todoapp.model.Prioridad;
import com.todoapp.model.Todo;
import com.todoapp.service.TodoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@Tag(name = "Tareas", description = "API para gestionar la lista de tareas")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar tareas", description = "Obtiene todas las tareas con filtros opcionales")
    public List<Todo> obtenerTodos(
            @Parameter(description = "Filtrar por estado completado") @RequestParam(required = false) Boolean completado,
            @Parameter(description = "Filtrar por prioridad: BAJA, MEDIA, ALTA") @RequestParam(required = false) Prioridad prioridad) {
        return service.obtenerTodos(completado, prioridad);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener tarea por ID")
    public ResponseEntity<Todo> obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nueva tarea")
    public ResponseEntity<Todo> crear(@Valid @RequestBody Todo todo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(todo));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tarea existente")
    public ResponseEntity<Todo> actualizar(@PathVariable Long id, @Valid @RequestBody Todo todo) {
        return service.actualizar(id, todo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar tarea")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (service.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
