package org.example.projectmanagerapp.controller;

import org.example.projectmanagerapp.entity.Project;
import org.example.projectmanagerapp.entity.Task;
import org.example.projectmanagerapp.entity.TaskType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.example.projectmanagerapp.service.TaskService;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class TaskControllerTest {

    private MockMvc mockMvc;

    @Mock
    private TaskService taskService;

    @InjectMocks
    private TaskController taskController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(taskController).build();
    }

    @Test
    void getAllTasks() throws Exception {
        Project project = new Project("testProject");
        List<Task> tasks = Arrays.asList(
                new Task("task1", "desc1", TaskType.HIGH_PRIORITY, project),
                new Task("task2", "desc2", TaskType.LOW_PRIORITY, project)
        );
        when(taskService.getAllTasks()).thenReturn(tasks);

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk());

        verify(taskService, times(1)).getAllTasks();
    }

    @Test
    void getTaskById() throws Exception {
        Project project = new Project("testProject");
        Task task = new Task("testTask", "test description", TaskType.MEDIUM_PRIORITY, project);
        when(taskService.getTaskById(anyLong())).thenReturn(task);

        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk());

        verify(taskService, times(1)).getTaskById(1L);
    }

    @Test
    void createTask() throws Exception {
        Project project = new Project("testProject");
        Task task = new Task("testTask", "test description", TaskType.HIGH_PRIORITY, project);
        when(taskService.createTask(any(Task.class))).thenReturn(task);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"testTask\",\"description\":\"test description\",\"taskType\":\"HIGH_PRIORITY\"}"))
                .andExpect(status().isOk());

        verify(taskService, times(1)).createTask(any(Task.class));
    }

    @Test
    void updateTask() throws Exception {
        Project project = new Project("testProject");
        Task task = new Task("updatedTask", "updated description", TaskType.LOW_PRIORITY, project);
        when(taskService.updateTask(anyLong(), any(Task.class))).thenReturn(task);

        mockMvc.perform(put("/api/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"updatedTask\",\"description\":\"updated description\",\"taskType\":\"LOW_PRIORITY\"}"))
                .andExpect(status().isOk());

        verify(taskService, times(1)).updateTask(eq(1L), any(Task.class));
    }

    @Test
    void deleteTask() throws Exception {
        mockMvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isOk());

        verify(taskService, times(1)).deleteTask(1L);
    }
}