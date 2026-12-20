package com.lucasabade.todoapi.task.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Dados recebidos na criação e na atualização de uma tarefa.
 * A validação fica aqui, e não na entidade, para a API responder
 * com mensagens claras quando o corpo da requisição vem inválido.
 */
public record TaskRequest(

        @NotBlank(message = "O título é obrigatório")
        @Size(max = 120, message = "O título deve ter no máximo 120 caracteres")
        String title,

        @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
        String description,

        boolean completed
) {
}
