package org.example.projectmanagerapp.service;

import org.example.projectmanagerapp.entity.Project;
import org.example.projectmanagerapp.entity.User;
import org.example.projectmanagerapp.repository.ProjectRepository;
import org.example.projectmanagerapp.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ProjectService projectService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllProjects() {
        Project project1 = new Project("Project 1");
        Project project2 = new Project("Project 2");
        List<Project> projects = Arrays.asList(project1, project2);

        when(projectRepository.findAll()).thenReturn(projects);

        List<Project> result = projectService.getAllProjects();

        assertEquals(2, result.size());
        verify(projectRepository, times(1)).findAll();
    }

    @Test
    void getProjectById() {
        Project project = new Project("Test Project");
        project.setId(1L);

        when(projectRepository.findById(anyLong())).thenReturn(Optional.of(project));

        Project result = projectService.getProjectById(1L);

        assertNotNull(result);
        assertEquals("Test Project", result.getName());
        verify(projectRepository, times(1)).findById(1L);
    }

    @Test
    void createProject() {
        Project project = new Project("New Project");

        when(projectRepository.save(any(Project.class))).thenReturn(project);

        Project result = projectService.createProject(project);

        assertNotNull(result);
        assertEquals("New Project", result.getName());
        verify(projectRepository, times(1)).save(project);
    }

    @Test
    void updateProject() {
        Project existingProject = new Project("Old Name");
        existingProject.setId(1L);

        Project updatedProject = new Project("New Name");

        when(projectRepository.findById(anyLong())).thenReturn(Optional.of(existingProject));
        when(projectRepository.save(any(Project.class))).thenReturn(existingProject);

        Project result = projectService.updateProject(1L, updatedProject);

        assertNotNull(result);
        assertEquals("New Name", result.getName());
        verify(projectRepository, times(1)).findById(1L);
        verify(projectRepository, times(1)).save(existingProject);
    }

    @Test
    void deleteProject() {
        Project project = new Project("Test Project");
        project.setId(1L);

        when(projectRepository.findById(anyLong())).thenReturn(Optional.of(project));
        doNothing().when(projectRepository).delete(any(Project.class));

        projectService.deleteProject(1L);

        verify(projectRepository, times(1)).findById(1L);
        verify(projectRepository, times(1)).delete(project);
    }

    @Test
    void assignUserToProject() {
        Project project = new Project("Test Project");
        project.setId(1L);

        User user = new User("testUser");
        user.setId(2L);

        when(projectRepository.findById(anyLong())).thenReturn(Optional.of(project));
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(user));
        when(projectRepository.save(any(Project.class))).thenReturn(project);

        Project result = projectService.assignUserToProject(1L, 2L);

        assertNotNull(result);
        assertTrue(result.getUsers().contains(user));
        assertTrue(user.getProjects().contains(project));
        verify(projectRepository, times(1)).findById(1L);
        verify(userRepository, times(1)).findById(2L);
        verify(projectRepository, times(1)).save(project);
    }
}