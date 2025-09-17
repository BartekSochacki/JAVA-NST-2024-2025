package org.example.projectmanagerapp.priority;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PriorityLevelTest {

    @Test
    void testHighPriority() {
        PriorityLevel priority = new HighPriority();
        assertEquals("High", priority.getPriority());
    }

    @Test
    void testMediumPriority() {
        PriorityLevel priority = new MediumPriority();
        assertEquals("Medium", priority.getPriority());
    }

    @Test
    void testLowPriority() {
        PriorityLevel priority = new LowPriority();
        assertEquals("Low", priority.getPriority());
    }
}