package org.example.projectmanagerapp.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

class UserTest {

    @Test
    void testConstructors() {
        User emptyUser = new User();
        assertNull(emptyUser.getId());
        assertNull(emptyUser.getUsername());

        String username = "testUser";
        User namedUser = new User(username);
        assertEquals(username, namedUser.getUsername());
    }

    @Test
    void testIdGetterSetter() {
        User user = new User();
        Long id = 1L;
        user.setId(id);
        assertEquals(id, user.getId());
    }

    @Test
    void testUsernameGetterSetter() {
        User user = new User();
        String username = "testUser";
        user.setUsername(username);
        assertEquals(username, user.getUsername());
    }

    @Test
    void testProjectsGetterSetter() {
        User user = new User();
        Set<Project> projects = new HashSet<>();
        Project project = new Project("Test Project");
        projects.add(project);

        user.setProjects(projects);
        assertEquals(projects, user.getProjects());
        assertEquals(1, user.getProjects().size());
    }
}