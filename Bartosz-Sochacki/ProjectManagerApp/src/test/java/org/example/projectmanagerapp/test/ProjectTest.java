package org.example.projectmanagerapp.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

class ProjectTest {

    @Test
    void testConstructors() {
        Project emptyProject = new Project();
        assertNull(emptyProject.getId());
        assertNull(emptyProject.getName());

        String projectName = "Test Project";
        Project namedProject = new Project(projectName);
        assertEquals(projectName, namedProject.getName());
    }

    @Test
    void testIdGetterSetter() {
        Project project = new Project();
        Long id = 1L;
        project.setId(id);
        assertEquals(id, project.getId());
    }

    @Test
    void testNameGetterSetter() {
        Project project = new Project();
        String name = "Test Project";
        project.setName(name);
        assertEquals(name, project.getName());
    }

    @Test
    void testUsersGetterSetter() {
        Project project = new Project();
        Set<User> users = new HashSet<>();
        User user = new User("testUser");
        users.add(user);

        project.setUsers(users);
        assertEquals(users, project.getUsers());
        assertEquals(1, project.getUsers().size());
    }

    @Test
    void testTasksGetterSetter() {
        Project project = new Project();
        Set<Task> tasks = new HashSet<>();
        Task task = new Task("Test Task", "Description", TaskType.MEDIUM_PRIORITY, project);
        tasks.add(task);

        project.setTasks(tasks);
        assertEquals(tasks, project.getTasks());
        assertEquals(1, project.getTasks().size());
    }

    @Test
    void testAddUser() {
        Project project = new Project("Test Project");
        User user = new User("testUser");

        project.addUser(user);

        assertTrue(project.getUsers().contains(user));
        assertTrue(user.getProjects().contains(project));
    }

    @Test
    void testRemoveUser() {
        Project project = new Project("Test Project");
        User user = new User("testUser");

        project.addUser(user);
        assertTrue(project.getUsers().contains(user));

        project.removeUser(user);
        assertFalse(project.getUsers().contains(user));
        assertFalse(user.getProjects().contains(project));
    }
}