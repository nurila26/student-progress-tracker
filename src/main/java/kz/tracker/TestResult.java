package kz.tracker;

/**
 * Result of one practice test in mathematics.
 * Score is in points from 0 to MAX_SCORE (UNT profile mathematics is out of 50).
 */
public record TestResult(String topic, int score) {

    public static final int MAX_SCORE = 50;

    public TestResult {
        if (topic == null || topic.isBlank()) {
            throw new IllegalArgumentException("Topic must not be empty");
        }
        if (score < 0 || score > MAX_SCORE) {
            throw new IllegalArgumentException(
                    "Score must be between 0 and " + MAX_SCORE + ", got " + score);
        }
    }

    /** Score as a percentage of the maximum, e.g. 40 of 50 -> 80.0 */
    public double percent() {
        return score * 100.0 / MAX_SCORE;
    }
}
