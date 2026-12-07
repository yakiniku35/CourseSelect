package project;

import java.util.ArrayList;

public class ScoreCalculator {

    public static final double DEFAULT_WEIGHT = 0.4;

    public static double calculateScore(Course course, double interest, double w) {
        if (course == null) {
            return 0.0;
        }
        double validInterest = Math.max(1.0, Math.min(10.0, interest));

        double prob = (course.getProbability() != null)
                ? course.getProbability()
                : ProbabilityCalculator.calculateProbability(course);

        double weightedRatio = w * prob + (1.0 - w) * (validInterest / 10.0);
        return weightedRatio * 100.0;
    }

    public static void fillAll(ArrayList<Course> courses, double[] interests) {
        fillAll(courses, interests, DEFAULT_WEIGHT);
    }

    public static void fillAll(ArrayList<Course> courses, double[] interests, double w) {
        if (courses == null || interests == null) {
            return;
        }

        int count = Math.min(courses.size(), interests.length);
        for (int i = 0; i < count; i++) {
            Course c = courses.get(i);
            if (c == null) continue;

            double finalScore = calculateScore(c, interests[i], w);
            c.setScore(finalScore);
        }
    }
}
