package com.lucasabade.todoapi.task;

import com.lucasabade.todoapi.task.dto.TaskRequest;
import com.lucasabade.todoapi.task.dto.TaskResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void createSalvaERetornaATarefa() {
        when(repository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TaskResponse response = service.create(
                new TaskRequest("Estudar Spring Boot", "Fazer o curso da Rocketseat", false));

        assertEquals("Estudar Spring Boot", response.title());
        assertEquals("Fazer o curso da Rocketseat", response.description());
        assertEquals(false, response.completed());
        verify(repository).save(any(Task.class));
    }

    @Test
    void findByIdInexistenteLancaExcecao() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void deleteInexistenteLancaExcecao() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> service.delete(99L));
    }
}
