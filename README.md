# Student Progress Tracker

![Tests](../../actions/workflows/tests.yml/badge.svg)

A small Java application that tracks students' practice test results in mathematics, covered by automated JUnit 5 tests.

The idea comes from my work as a mathematics curator at Juz40: every week I checked students' tests, looked for weak topics and decided who needed extra help. This project automates those checks and tests that the calculations are correct.

## Features

- Add students to a group and record practice test results (0–50 points, like UNT profile mathematics)
- Average score, progress (last test − first test) and weakest topic for each student
- Group average and ranking
- List of students who need attention (average below a threshold)
- Input validation: invalid scores, empty names and duplicate students are rejected

## Testing

- **39 automated tests** with JUnit 5
- Techniques: boundary value analysis, equivalence classes, positive and negative tests
- JUnit features: `@ParameterizedTest` with `@ValueSource`, `@CsvSource`, `@NullAndEmptySource`; `@Nested`, `@BeforeEach`, `@DisplayName`, `assertThrows`
- Tests run automatically on every push with **GitHub Actions**
- Requirements, checklist, test cases and a sample bug report: [docs/test-cases.md](docs/test-cases.md)

## Tech stack

Java 17 · Maven · JUnit 5 · Git · GitHub Actions

## How to run

```bash
# run all tests
mvn test

# run the demo report
mvn compile
java -cp target/classes kz.tracker.Main
```

Or open the folder in IntelliJ IDEA as a Maven project and run the tests from `src/test/java`.

## Project structure

```
src/main/java/kz/tracker/
  TestResult.java       one test result with validation
  Student.java          student, average, progress, weakest topic
  ProgressTracker.java  group of students, ranking, "need attention"
  Main.java             demo report
src/test/java/kz/tracker/
  TestResultTest.java
  StudentTest.java
  ProgressTrackerTest.java
docs/test-cases.md      test documentation
```
