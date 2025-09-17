package org.example.projectmanagerapp.controller;

import org.example.projectmanagerapp.entity.Project;
import org.example.projectmanagerapp.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@Tag(name = "project-controller", description = "API do zarządzania projektami")
public class ProjectController {

    private final ProjectService projectService;

    @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    @Operation(summary = "Pobierz wszystkie projekty", description = "Zwraca listę wszystkich projektów w systemie")
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @PostMapping
    @Operation(summary = "Utwórz nowy projekt", description = "Tworzy nowy projekt w systemie")
    public Project createProject(
            @Parameter(description = "Dane nowego projektu", required = true)
            @RequestBody Project project) {
        return projectService.createProject(project);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Aktualizuj projekt", description = "Aktualizuje istniejący projekt na podstawie ID")
    public Project updateProject(
            @Parameter(description = "ID projektu do aktualizacji", required = true)
            @PathVariable Long id,
            @Parameter(description = "Zaktualizowane dane projektu", required = true)
            @RequestBody Project projectDetails) {
        return projectService.updateProject(id, projectDetails);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Usuń projekt", description = "Usuwa projekt na podstawie ID")
    public void deleteProject(
            @Parameter(description = "ID projektu do usunięcia", required = true)
            @PathVariable Long id) {
        projectService.deleteProject(id);
    }
    @GetMapping("/{id}")
    @Operation(summary = "Pobierz projekt po ID", description = "Zwraca projekt o podanym ID")
    public Project getProjectById(
            @Parameter(description = "ID projektu do pobrania", required = true)
            @PathVariable Long id) {
        return projectService.getProjectById(id);
    }
}