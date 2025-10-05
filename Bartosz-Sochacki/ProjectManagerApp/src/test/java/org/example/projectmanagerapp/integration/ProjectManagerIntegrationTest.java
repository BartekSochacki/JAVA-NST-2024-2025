package org.example.projectmanagerapp.integration;

import org.example.projectmanagerapp.entity.Project;
import org.example.projectmanagerapp.entity.Task;
import org.example.projectmanagerapp.entity.TaskType;
import org.example.projectmanagerapp.entity.User;
import org.example.projectmanagerapp.repository.ProjectRepository;
import org.example.projectmanagerapp.repository.TaskRepository;
import org.example.projectmanagerapp.repository.UserRepository;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
@Tag("integration")
public class ProjectManagerIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Test
    public void testUserProjectRelationship() {

        User user = new User("integrationUser");
        userRepository.save(user);

        Project project = new Project("integrationProject");
        projectRepository.save(project);


        project.addUser(user);
        projectRepository.save(project);


        Project foundProject = projectRepository.findById(project.getId()).orElseThrow();
        User foundUser = userRepository.findById(user.getId()).orElseThrow();


        assertTrue(foundProject.getUsers().contains(foundUser));
        assertTrue(foundUser.getProjects().contains(foundProject));


        project.removeUser(user);
        projectRepository.save(project);


        Project updatedProject = projectRepository.findById(project.getId()).orElseThrow();
        User updatedUser = userRepository.findById(user.getId()).orElseThrow();


        assertFalse(updatedProject.getUsers().contains(updatedUser));
        assertFalse(updatedUser.getProjects().contains(updatedProject));
    }

    @Test
    public void testProjectTaskRelationship() {
        Project project = new Project("taskProject");
        projectRepository.save(project);


        Task task = new Task("testTask", "Test task description", TaskType.MEDIUM_PRIORITY, project);
        taskRepository.save(task);


        Project foundProject = projectRepository.findById(project.getId()).orElseThrow();
        Task foundTask = taskRepository.findById(task.getId()).orElseThrow();


        assertEquals(project.getId(), foundTask.getProject().getId());
        assertTrue(foundProject.getTasks().stream()
                .anyMatch(t -> t.getId().equals(foundTask.getId())));
    }

    @Test
    public void testCompleteWorkflow() {

        User user = new User("workflowUser");
        userRepository.save(user);


        Project project = new Project("workflowProject");
        projectRepository.save(project);


        project.addUser(user);
        projectRepository.save(project);


        Task task = new Task("workflowTask", "Workflow task description", TaskType.HIGH_PRIORITY, project);
        taskRepository.save(task);


        Project foundProject = projectRepository.findById(project.getId()).orElseThrow();
        User foundUser = userRepository.findById(user.getId()).orElseThrow();
        Task foundTask = taskRepository.findById(task.getId()).orElseThrow();


        assertTrue(foundProject.getUsers().contains(foundUser));
        assertTrue(foundUser.getProjects().contains(foundProject));
        assertEquals(foundProject.getId(), foundTask.getProject().getId());
        assertTrue(foundProject.getTasks().stream()
                .anyMatch(t -> t.getId().equals(foundTask.getId())));
    }
}