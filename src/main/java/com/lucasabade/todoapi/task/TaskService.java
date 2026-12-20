package com.lucasabade.todoapi.task;

import com.lucasabade.todoapi.task.dto.TaskRequest;
import com.lucasabade.todoapi.task.dto.TaskResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Regras de negócio das tarefas. O controller só recebe e devolve
 * HTTP; quem decide o que fazer com os dados é esta camada.
 */
@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> listAll() {
        return repository.findAll().stream()
                .map(TaskResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        return TaskResponse.from(getTaskOrThrow(id));
    }

    @Transactional
    public TaskResponse create(TaskRequest request) {
        Task task = new Task(request.title(), request.description(), request.completed());
        return TaskResponse.from(repository.save(task));
    }

    @Transactional
    public TaskResponse update(Long id, TaskRequest request) {
        Task task = getTaskOrThrow(id);
        task.update(request.title(), request.description(), request.completed());
        return TaskResponse.from(repository.save(task));
    }

    @Transactional
    public void delete(Long id) {
        Task task = getTaskOrThrow(id);
        repository.delete(task);
    }

    private Task getTaskOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }
}
