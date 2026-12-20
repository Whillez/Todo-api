package com.lucasabade.todoapi.task;

/**
 * Lançada quando uma tarefa não existe. O GlobalExceptionHandler
 * transforma esta exceção em uma resposta HTTP 404 padronizada.
 */
public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("Tarefa não encontrada: id " + id);
    }
}
