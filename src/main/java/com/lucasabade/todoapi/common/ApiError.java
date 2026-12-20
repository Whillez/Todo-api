package com.lucasabade.todoapi.common;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Formato único de erro da API, para quem consome sempre saber
 * onde procurar o status, a mensagem e os detalhes de validação.
 */
public record ApiError(
        int status,
        String error,
        String message,
        String path,
        LocalDateTime timestamp,
        List<String> details
) {

    public ApiError(int status, String error, String message, String path) {
        this(status, error, message, path, LocalDateTime.now(), List.of());
    }

    public ApiError(int status, String error, String message, String path, List<String> details) {
        this(status, error, message, path, LocalDateTime.now(), details);
    }
}
