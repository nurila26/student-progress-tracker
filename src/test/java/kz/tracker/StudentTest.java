package kz.tracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student("Aruzhan");
    }

    @Test
    void trimsName() {
        assertEquals("Dias", new Student("  Dias ").getName());
    }

    @Test
    void rejectsEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> new Student(""));
    }

    @Nested
    @DisplayName("Student without results")
    class Empty {

        @Test
        void averageIsZero() {
            assertEquals(0.0, student.averageScore());
        }

        @Test
        void progressIsZero() {
            assertEquals(0, student.progress());
        }

        @Test
        void hasNoWeakestTopic() {
            assertTrue(student.weakestTopic().isEmpty());
        }
    }

    @Nested
    @DisplayName("Student with results")
    class WithResults {

        @BeforeEach
        void addResults() {
            student.addResult(new TestResult("Equations", 30));
            student.addResult(new TestResult("Geometry", 20));
            student.addResult(new TestResult("Functions", 40));
        }

        @Test
        void calculatesAverage() {
            assertEquals(30.0, student.averageScore(), 0.001);
        }

        @Test
        void progressIsLastMinusFirst() {
            assertEquals(10, student.progress());
        }

        @Test
        void negativeProgressWhenScoresDrop() {
            student.addResult(new TestResult("Trigonometry", 25));
            assertEquals(-5, student.progress());
        }

        @Test
        void findsWeakestTopic() {
            assertEquals("Geometry", student.weakestTopic().orElseThrow());
        }

        @Test
        void resultsCannotBeChangedFromOutside() {
            assertThrows(UnsupportedOperationException.class,
                    () -> student.getResults().clear());
        }
    }

    @Test
    void oneResultGivesZeroProgress() {
        student.addResult(new TestResult("Equations", 45));
        assertEquals(0, student.progress());
    }

    @Test
    void rejectsNullResult() {
        assertThrows(IllegalArgumentException.class, () -> student.addResult(null));
    }
}
