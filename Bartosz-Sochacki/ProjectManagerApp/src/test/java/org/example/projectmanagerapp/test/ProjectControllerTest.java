package org.example.projectmanagerapp.controller;

import org.example.projectmanagerapp.entity.Project;
import org.example.projectmanagerapp.entity.User;
import org.example.projectmanagerapp.service.ProjectService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProjectControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ProjectService projectService;

    @InjectMocks
    private ProjectController projectController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(projectController).build();
    }

    @Test
    void getAllProjects() throws Exception {
        List<Project> projects = Arrays.asList(new Project("project1"), new Project("project2"));
        when(projectService.getAllProjects()).thenReturn(projects);

        mockMvc.perform(get("/api/projects"))
                .andExpect(status().isOk());

        verify(projectService, times(1)).getAllProjects();
    }

    @Test
    void getProjectById() throws Exception {
        Project project = new Project("testProject");
        when(projectService.getProjectById(anyLong())).thenReturn(project);

        mockMvc.perform(get("/api/projects/1"))
                .andExpect(status().isOk());

        verify(projectService, times(1)).getProjectById(1L);
    }

    @Test
    void createProject() throws Exception {
        Project project = new Project("testProject");
        when(projectService.createProject(any(Project.class))).thenReturn(project);

        mockMvc.perform(post("/api/projects")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"testProject\"}"))
                .andExpect(status().isOk());

        verify(projectService, times(1)).createProject(any(Project.class));
    }

    @Test
    void updateProject() throws Exception {
        Project project = new Project("updatedProject");
        when(projectService.updateProject(anyLong(), any(Project.class))).thenReturn(project);

        mockMvc.perform(put("/api/projects/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"updatedProject\"}"))
                .andExpect(status().isOk());

        verify(projectService, times(1)).updateProject(eq(1L), any(Project.class));
    }

    @Test
    void deleteProject() throws Exception {
        mockMvc.perform(delete("/api/projects/1"))
                .andExpect(status().isOk());

        verify(projectService, times(1)).deleteProject(1L);
    }

    @Test
    void assignUserToProject() throws Exception {
        Project project = new Project("testProject");
        User user = new User("testUser");
        project.addUser(user);

        when(projectService.assignUserToProject(anyLong(), anyLong())).thenReturn(project);

        mockMvc.perform(put("/api/projects/1/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userId\":2}"))
                .andExpect(status().isOk());

        verify(projectService, times(1)).assignUserToProject(eq(1L), eq(2L));
    }

    @Test
    void getProjectUsers() throws Exception {
        Project project = new Project("testProject");
        User user1 = new User("user1");
        User user2 = new User("user2");

        Set<User> users = new HashSet<>();
        users.add(user1);
        users.add(user2);

        project.setUsers(users);

        when(projectService.getProjectById(anyLong())).thenReturn(project);

        mockMvc.perform(get("/api/projects/1/users"))
                .andExpect(status().isOk());

        verify(projectService, times(1)).getProjectById(1L);
    }
}