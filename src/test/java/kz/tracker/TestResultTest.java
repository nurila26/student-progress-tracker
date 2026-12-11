package kz.tracker;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TestResultTest {

    // Boundary value analysis: valid edges 0 and 50, invalid neighbours -1 and 51
    @ParameterizedTest(name = "score {0} is accepted")
    @ValueSource(ints = {0, 1, 25, 49, 50})
    void acceptsScoresInsideRange(int score) {
        assertEquals(score, new TestResult("Algebra", score).score());
    }

    @ParameterizedTest(name = "score {0} is rejected")
    @ValueSource(ints = {-1, 51, -100, 1000})
    void rejectsScoresOutsideRange(int score) {
        assertThrows(IllegalArgumentException.class, () -> new TestResult("Algebra", score));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    @DisplayName("Empty or blank topic is rejected")
    void rejectsBlankTopic(String topic) {
        assertThrows(IllegalArgumentException.class, () -> new TestResult(topic, 10));
    }

    @ParameterizedTest(name = "{0} points = {1}%")
    @CsvSource({"0, 0.0", "25, 50.0", "40, 80.0", "50, 100.0"})
    void calculatesPercent(int score, double expectedPercent) {
        assertEquals(expectedPercent, new TestResult("Algebra", score).percent(), 0.001);
    }

    @Test
    void errorMessageExplainsTheProblem() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new TestResult("Algebra", 60));
        assertTrue(e.getMessage().contains("60"));
    }
}
