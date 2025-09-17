package org.example.projectmanagerapp.entity;

import org.example.projectmanagerapp.priority.HighPriority;
import org.example.projectmanagerapp.priority.PriorityLevel;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void testConstructors() {
        Task emptyTask = new Task();
        assertNull(emptyTask.getId());
        assertNull(emptyTask.getTitle());
        assertNull(emptyTask.getDescription());
        assertNull(emptyTask.getTaskType());
        assertNull(emptyTask.getProject());

        Project project = new Project("Test Project");
        String title = "Test Task";
        String description = "Test Description";
        TaskType taskType = TaskType.HIGH_PRIORITY;

        Task fullTask = new Task(title, description, taskType, project);
        assertEquals(title, fullTask.getTitle());
        assertEquals(description, fullTask.getDescription());
        assertEquals(taskType, fullTask.getTaskType());
        assertEquals(project, fullTask.getProject());
    }

    @Test
    void testIdGetterSetter() {
        Task task = new Task();
        Long id = 1L;
        task.setId(id);
        assertEquals(id, task.getId());
    }

    @Test
    void testTitleGetterSetter() {
        Task task = new Task();
        String title = "Test Title";
        task.setTitle(title);
        assertEquals(title, task.getTitle());
    }

    @Test
    void testDescriptionGetterSetter() {
        Task task = new Task();
        String description = "Test Description";
        task.setDescription(description);
        assertEquals(description, task.getDescription());
    }

    @Test
    void testTaskTypeGetterSetter() {
        Task task = new Task();
        TaskType taskType = TaskType.LOW_PRIORITY;
        task.setTaskType(taskType);
        assertEquals(taskType, task.getTaskType());
    }

    @Test
    void testProjectGetterSetter() {
        Task task = new Task();
        Project project = new Project("Test Project");
        task.setProject(project);
        assertEquals(project, task.getProject());
    }

    @Test
    void testPriorityLevelGetterSetter() {
        Task task = new Task();
        PriorityLevel priorityLevel = new HighPriority();
        task.setPriorityLevel(priorityLevel);
        assertEquals(priorityLevel, task.getPriorityLevel());
    }
}