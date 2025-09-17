package org.example.projectmanagerapp.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTypeTest {

    @Test
    void testEnumValues() {
        assertEquals(3, TaskType.values().length);
        assertEquals(TaskType.HIGH_PRIORITY, TaskType.valueOf("HIGH_PRIORITY"));
        assertEquals(TaskType.MEDIUM_PRIORITY, TaskType.valueOf("MEDIUM_PRIORITY"));
        assertEquals(TaskType.LOW_PRIORITY, TaskType.valueOf("LOW_PRIORITY"));
    }
}