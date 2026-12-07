package project;

import java.util.ArrayList;

public class CourseSorter {

    public static ArrayList<Course> sortByScore(ArrayList<Course> courses) {
        if (courses == null || courses.isEmpty()) {
            return courses;
        }

        int n = courses.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                Course c1 = courses.get(j);
                Course c2 = courses.get(j + 1);

                double score1 = (c1.getScore() != null) ? c1.getScore() : 0.0;
                double score2 = (c2.getScore() != null) ? c2.getScore() : 0.0;
                double prob1 = (c1.getProbability() != null) ? c1.getProbability() : 0.0;
                double prob2 = (c2.getProbability() != null) ? c2.getProbability() : 0.0;

                boolean shouldSwap = false;
                if (score1 < score2) {
                    shouldSwap = true;
                } else if (Math.abs(score1 - score2) < 1e-6 && prob1 < prob2) {
                    shouldSwap = true;
                }

                if (shouldSwap) {
                    courses.set(j, c2);
                    courses.set(j + 1, c1);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            courses.get(i).setSeq(i + 1);
        }

        return courses;
    }
}
