package org.example.projectmanagerapp.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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