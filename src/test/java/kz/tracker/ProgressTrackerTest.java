package kz.tracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProgressTrackerTest {

    private ProgressTracker tracker;

    @BeforeEach
    void setUp() {
        tracker = new ProgressTracker();
    }

    @Test
    void newTrackerIsEmpty() {
        assertEquals(0, tracker.size());
        assertEquals(0.0, tracker.groupAverage());
        assertTrue(tracker.ranking().isEmpty());
    }

    @Test
    void addsStudent() {
        tracker.addStudent("Aruzhan");
        assertEquals(1, tracker.size());
    }

    @Test
    @DisplayName("Duplicate names are rejected, ignoring case and spaces")
    void rejectsDuplicateStudent() {
        tracker.addStudent("Aruzhan");
        assertThrows(IllegalArgumentException.class, () -> tracker.addStudent(" aruzhan "));
    }

    @Test
    void findsStudentIgnoringCase() {
        tracker.addStudent("Dias");
        assertEquals("Dias", tracker.getStudent("DIAS").getName());
    }

    @Test
    void unknownStudentThrows() {
        assertThrows(IllegalArgumentException.class, () -> tracker.getStudent("Nobody"));
        assertThrows(IllegalArgumentException.class, () -> tracker.recordResult("Nobody", "Algebra", 10));
    }

    @Test
    void invalidScoreIsNotSaved() {
        tracker.addStudent("Dias");
        assertThrows(IllegalArgumentException.class, () -> tracker.recordResult("Dias", "Algebra", 70));
        assertTrue(tracker.getStudent("Dias").getResults().isEmpty());
    }

    @Test
    void calculatesGroupAverage() {
        tracker.addStudent("A");
        tracker.addStudent("B");
        tracker.recordResult("A", "Algebra", 40);
        tracker.recordResult("B", "Algebra", 20);
        assertEquals(30.0, tracker.groupAverage(), 0.001);
    }

    @Test
    void findsStudentsWhoNeedAttention() {
        tracker.addStudent("Strong");
        tracker.addStudent("Weak");
        tracker.addStudent("Weakest");
        tracker.addStudent("NoResults");
        tracker.recordResult("Strong", "Algebra", 45);
        tracker.recordResult("Weak", "Algebra", 22);
        tracker.recordResult("Weakest", "Algebra", 10);

        List<String> names = tracker.needAttention(25).stream().map(Student::getName).toList();

        assertEquals(List.of("Weakest", "Weak"), names);
    }

    @Test
    void scoreEqualToThresholdDoesNotNeedAttention() {
        tracker.addStudent("Edge");
        tracker.recordResult("Edge", "Algebra", 25);
        assertTrue(tracker.needAttention(25).isEmpty());
    }

    @Test
    void ranksStudentsBestFirst() {
        tracker.addStudent("Second");
        tracker.addStudent("First");
        tracker.addStudent("Third");
        tracker.recordResult("Second", "Algebra", 30);
        tracker.recordResult("First", "Algebra", 45);
        tracker.recordResult("Third", "Algebra", 12);

        List<String> names = tracker.ranking().stream().map(Student::getName).toList();

        assertEquals(List.of("First", "Second", "Third"), names);
    }
}
