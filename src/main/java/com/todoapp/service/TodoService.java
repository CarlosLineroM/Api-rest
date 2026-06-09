package com.todoapp.service;

import com.todoapp.model.Prioridad;
import com.todoapp.model.Todo;
import com.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public List<Todo> obtenerTodos(Boolean completado, Prioridad prioridad) {
        if (completado != null && prioridad != null) {
            return repository.findByCompletadoAndPrioridad(completado, prioridad);
        }
        if (completado != null) {
            return repository.findByCompletado(completado);
        }
        if (prioridad != null) {
            return repository.findByPrioridad(prioridad);
        }
        return repository.findAll();
    }

    public Optional<Todo> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Todo crear(Todo todo) {
        return repository.save(todo);
    }

    public Optional<Todo> actualizar(Long id, Todo datos) {
        return repository.findById(id).map(todo -> {
            todo.setTitulo(datos.getTitulo());
            todo.setDescripcion(datos.getDescripcion());
            todo.setCompletado(datos.isCompletado());
            todo.setPrioridad(datos.getPrioridad());
            todo.setFechaLimite(datos.getFechaLimite());
            return repository.save(todo);
        });
    }

    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
