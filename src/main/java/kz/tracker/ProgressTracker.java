package kz.tracker;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Keeps a group of students and answers the questions a curator asks every week. */
public class ProgressTracker {

    private final Map<String, Student> students = new LinkedHashMap<>();

    public Student addStudent(String name) {
        Student student = new Student(name);
        String key = student.getName().toLowerCase();
        if (students.containsKey(key)) {
            throw new IllegalArgumentException("Student already exists: " + student.getName());
        }
        students.put(key, student);
        return student;
    }

    public Student getStudent(String name) {
        Student student = students.get(name == null ? "" : name.trim().toLowerCase());
        if (student == null) {
            throw new IllegalArgumentException("No such student: " + name);
        }
        return student;
    }

    public void recordResult(String studentName, String topic, int score) {
        getStudent(studentName).addResult(new TestResult(topic, score));
    }

    public int size() {
        return students.size();
    }

    /** Average of all students' averages, or 0 for an empty group. */
    public double groupAverage() {
        return students.values().stream()
                .mapToDouble(Student::averageScore)
                .average()
                .orElse(0.0);
    }

    /** Students whose average is below the threshold, lowest first. */
    public List<Student> needAttention(double threshold) {
        List<Student> result = new ArrayList<>();
        for (Student s : students.values()) {
            if (!s.getResults().isEmpty() && s.averageScore() < threshold) {
                result.add(s);
            }
        }
        result.sort(Comparator.comparingDouble(Student::averageScore));
        return result;
    }

    /** All students sorted by average score, best first. */
    public List<Student> ranking() {
        List<Student> result = new ArrayList<>(students.values());
        result.sort(Comparator.comparingDouble(Student::averageScore).reversed());
        return result;
    }
}
