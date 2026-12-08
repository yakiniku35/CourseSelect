import java.util.ArrayList;

public class courseList {

    public static String formatPercentage(double probability) {
        if (Double.isNaN(probability) || probability < 0) {
            return "-";
        }
        double clamped = Math.min(1.0, probability);
        return String.format("%.1f%%", clamped * 100.0);
    }

    public static String formatScore(double score) {
        if (Double.isNaN(score) || score < 0) {
            return "-";
        }
        return String.format("%.2f", score);
    }

    public static void printTable(ArrayList<Course> courses, boolean showCalculated) {
        if (courses == null || courses.isEmpty()) {
            System.out.println("目前沒有任何課程資料。");
            return;
        }

        System.out.println("\n==================== 選課分析表格 ====================");
        System.out.printf("%-4s | %-10s | %-28s | %-5s | %-8s | %-18s | %-8s | %-8s%n",
                "序號", "科目代號", "科目名稱", "學分", "教師", "上課時間/地點", "機率", "分數");
        System.out.println("--------------------------------------------------------------------------------------------------------");

        for (Course c : courses) {
            String probStr = showCalculated ? formatPercentage(c.getProbability()) : "-";
            String scoreStr = showCalculated ? formatScore(c.getScore()) : "-";
            String timeLoc = c.getCourseTime() + " / " + c.getCourseLocation();

            System.out.printf("%-4d | %-10s | %-28s | %-5.1f | %-8s | %-18s | %-8s | %-8s%n",
                    c.getCourseSeq(),
                    safeStr(c.getCourseCode()),
                    truncate(safeStr(c.getCourseName()), 28),
                    c.getCourseCredit(),
                    truncate(safeStr(c.getCourseTeacher()), 8),
                    truncate(timeLoc, 18),
                    probStr,
                    scoreStr);
        }
        System.out.println("========================================================\n");
    }

    private static String safeStr(String s) {
        return s == null ? "" : s;
    }

    private static String truncate(String s, int maxLen) {
        if (s.length() <= maxLen) {
            return s;
        }
        return s.substring(0, maxLen - 1) + "…";
    }
}
