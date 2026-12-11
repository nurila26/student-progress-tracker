package kz.tracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/** A student and the results of their practice tests, in the order they were taken. */
public class Student {

    private final String name;
    private final List<TestResult> results = new ArrayList<>();

    public Student(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be empty");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public void addResult(TestResult result) {
        if (result == null) {
            throw new IllegalArgumentException("Result must not be null");
        }
        results.add(result);
    }

    public List<TestResult> getResults() {
        return Collections.unmodifiableList(results);
    }

    /** Average score in points, or 0 when the student has no results yet. */
    public double averageScore() {
        return results.stream()
                .mapToInt(TestResult::score)
                .average()
                .orElse(0.0);
    }

    /** Difference between the last and the first test. Positive means the student improved. */
    public int progress() {
        if (results.size() < 2) {
            return 0;
        }
        return results.get(results.size() - 1).score() - results.get(0).score();
    }

    /** The topic with the lowest score, if there are any results. */
    public Optional<String> weakestTopic() {
        return results.stream()
                .min((a, b) -> Integer.compare(a.score(), b.score()))
                .map(TestResult::topic);
    }
}
