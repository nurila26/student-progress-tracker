package kz.tracker;

/** Small demo: fills a group with sample results and prints a weekly report. */
public class Main {

    public static void main(String[] args) {
        ProgressTracker tracker = new ProgressTracker();
        tracker.addStudent("Aruzhan");
        tracker.addStudent("Dias");
        tracker.addStudent("Madina");

        tracker.recordResult("Aruzhan", "Equations", 32);
        tracker.recordResult("Aruzhan", "Functions", 38);
        tracker.recordResult("Aruzhan", "Geometry", 41);

        tracker.recordResult("Dias", "Equations", 18);
        tracker.recordResult("Dias", "Functions", 22);
        tracker.recordResult("Dias", "Geometry", 15);

        tracker.recordResult("Madina", "Equations", 27);
        tracker.recordResult("Madina", "Functions", 29);

        System.out.println("=== Weekly report ===");
        System.out.printf("Group average: %.1f / %d%n", tracker.groupAverage(), TestResult.MAX_SCORE);
        System.out.println();
        System.out.println("Ranking:");
        for (Student s : tracker.ranking()) {
            System.out.printf("  %-8s avg %.1f, progress %+d, weakest topic: %s%n",
                    s.getName(), s.averageScore(), s.progress(), s.weakestTopic().orElse("-"));
        }
        System.out.println();
        System.out.println("Need attention (average below 25):");
        for (Student s : tracker.needAttention(25)) {
            System.out.println("  " + s.getName());
        }
    }
}
