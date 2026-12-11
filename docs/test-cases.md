# Test documentation

## Requirements under test

| ID | Requirement |
|----|-------------|
| R1 | A test score is a whole number from 0 to 50 points |
| R2 | A topic and a student name must not be empty |
| R3 | Student names are unique in a group, ignoring case and extra spaces |
| R4 | Average score of a student without results is 0 |
| R5 | Progress = last score − first score; 0 when there are fewer than 2 results |
| R6 | "Need attention" lists students with an average strictly below the threshold, lowest first; students without results are not listed |
| R7 | Ranking lists students by average score, best first |

## Checklist

- [x] Score boundaries 0 and 50 accepted, -1 and 51 rejected (R1)
- [x] Empty, blank and null topic rejected (R2)
- [x] Empty student name rejected, spaces around a name trimmed (R2)
- [x] Duplicate student with different case rejected (R3)
- [x] Average and progress of an empty student are 0 (R4, R5)
- [x] Progress is negative when scores drop (R5)
- [x] Student exactly at the threshold is not flagged (R6)
- [x] Invalid score is not saved to the student (R1)
- [x] Results list cannot be modified from outside the class

## Test cases

| ID | Title | Steps | Expected result | Technique | Automated in |
|----|-------|-------|-----------------|-----------|--------------|
| TC-01 | Minimum valid score | Create result with score 0 | Result is created | Boundary values | `TestResultTest.acceptsScoresInsideRange` |
| TC-02 | Maximum valid score | Create result with score 50 | Result is created | Boundary values | `TestResultTest.acceptsScoresInsideRange` |
| TC-03 | Score above maximum | Create result with score 51 | `IllegalArgumentException` | Boundary values | `TestResultTest.rejectsScoresOutsideRange` |
| TC-04 | Negative score | Create result with score -1 | `IllegalArgumentException` | Boundary values | `TestResultTest.rejectsScoresOutsideRange` |
| TC-05 | Duplicate student, other case | Add "Aruzhan", then " aruzhan " | Second call throws | Equivalence classes | `ProgressTrackerTest.rejectsDuplicateStudent` |
| TC-06 | Progress with one result | Add one result of 45 | Progress is 0 | Edge case | `StudentTest.oneResultGivesZeroProgress` |
| TC-07 | Threshold edge | Student with average 25, threshold 25 | Not in "need attention" | Boundary values | `ProgressTrackerTest.scoreEqualToThresholdDoesNotNeedAttention` |
| TC-08 | Invalid score not saved | Record score 70 for existing student | Exception, student still has 0 results | Negative test | `ProgressTrackerTest.invalidScoreIsNotSaved` |

## Sample bug report

**Title:** Student with the same name in different case can be added twice

| Field | Value |
|-------|-------|
| Severity | Major |
| Priority | High |
| Environment | Java 17, version 1.0.0 |
| Steps | 1. `addStudent("Aruzhan")` 2. `addStudent("aruzhan")` |
| Expected | Second call throws `IllegalArgumentException` (R3) |
| Actual | Two students are created; results are split between them |
| Status | Fixed: names are compared in lower case after trimming; covered by TC-05 |
