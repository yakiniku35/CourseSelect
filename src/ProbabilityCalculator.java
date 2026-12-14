package src;
import java.util.ArrayList;

public class ProbabilityCalculator {

    public static double calculateProbability(Course course) {
        if (course == null) {
            return 0.0;
        }
        int quota = course.getCourseQuota();
        int applicants = course.getCourseApplicants();

        if (applicants <= 0) {
            return 1.0;
        }
        return Math.min(1.0, (double) quota / applicants);
    }

    public static ArrayList<String> fillAll(ArrayList<Course> courses) {
        ArrayList<String> warnings = new ArrayList<>();
        if (courses == null) {
            return warnings;
        }

        for (Course c : courses) {
            if (c == null) continue;

            String status = c.getCourseStatus();
            if (status != null && !status.trim().equals("正常")) {
                warnings.add("⚠️ 課程狀態異動警告：【" + c.getCourseName() + "】狀態為「" + status + "」");
            }

            double prob = calculateProbability(c);
            c.setProbability(prob);
        }

        return warnings;
    }
}
