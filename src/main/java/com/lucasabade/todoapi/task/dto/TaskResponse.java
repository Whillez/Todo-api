package com.lucasabade.todoapi.task.dto;

import com.lucasabade.todoapi.task.Task;

import java.time.LocalDateTime;

/**
 * Dados devolvidos pela API. Separar request/response da entidade
 * evita expor a estrutura interna do banco para quem consome a API.
 */
public record TaskResponse(
        Long id,
        String title,
        String description,
        boolean completed,
        LocalDateTime createdAt
) {

    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getCreatedAt()
        );
    }
}
