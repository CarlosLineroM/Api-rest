package com.todoapp.repository;

import com.todoapp.model.Prioridad;
import com.todoapp.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    List<Todo> findByCompletado(boolean completado);

    List<Todo> findByPrioridad(Prioridad prioridad);

    List<Todo> findByCompletadoAndPrioridad(boolean completado, Prioridad prioridad);
}
