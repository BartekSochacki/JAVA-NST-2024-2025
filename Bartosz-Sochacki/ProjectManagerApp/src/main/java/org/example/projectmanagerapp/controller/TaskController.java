package org.example.projectmanagerapp.controller;

import org.example.projectmanagerapp.entity.Task;
import org.example.projectmanagerapp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "task-controller", description = "API do zarządzania zadaniami")
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @Operation(summary = "Pobierz wszystkie zadania", description = "Zwraca listę wszystkich zadań w systemie")
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @PostMapping
    @Operation(summary = "Utwórz nowe zadanie", description = "Tworzy nowe zadanie w systemie")
    public Task createTask(
            @Parameter(description = "Dane nowego zadania", required = true)
            @RequestBody Task task) {
        return taskService.createTask(task);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Aktualizuj zadanie", description = "Aktualizuje istniejące zadanie na podstawie ID")
    public Task updateTask(
            @Parameter(description = "ID zadania do aktualizacji", required = true)
            @PathVariable Long id,
            @Parameter(description = "Zaktualizowane dane zadania", required = true)
            @RequestBody Task taskDetails) {
        return taskService.updateTask(id, taskDetails);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Usuń zadanie", description = "Usuwa zadanie na podstawie ID")
    public void deleteTask(
            @Parameter(description = "ID zadania do usunięcia", required = true)
            @PathVariable Long id) {
        taskService.deleteTask(id);
    }
    @GetMapping("/{id}")
    @Operation(summary = "Pobierz zadanie po ID", description = "Zwraca zadanie o podanym ID")
    public Task getTaskById(
            @Parameter(description = "ID zadania do pobrania", required = true)
            @PathVariable Long id) {
        return taskService.getTaskById(id);
    }
}