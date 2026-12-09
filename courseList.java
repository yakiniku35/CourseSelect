import java.util.ArrayList;

public class CourseList {
	
    public static String formatPercentage(Double probability) {
        if (probability == null || Double.isNaN(probability) || probability < 0.0) {
            return "-";
        }
        double clamped = Math.min(1.0, probability);
        return String.format("%.1f%%", clamped * 100.0);
    }

    public static String formatScore(Double score) {
        if (score == null || Double.isNaN(score) || score < 0.0) {
            return "-";
        }
        return String.format("%.2f", score);
    }

    // 印出完整選課表格（支援在尚未算機率/分數時也能印出）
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
        	if(c == null) {
        		continue;
        	}
        	
            String probStr = showCalculated ? formatPercentage(c.getProbability()) : "-";
            String scoreStr = showCalculated ? formatScore(c.getScore()) : "-";
            String timeLoc = safeStr(c.getCourseTime()) + " / " + safeStr(c.getCourseLocation());

            System.out.printf("%-4d | %-10s | %-28s | %-5s | %-8s | %-18s | %-8s | %-8s%n",
                    c.getCourseSeq(),
                    truncate(safeStr(c.getCourseCode()), 10),
                    truncate(safeStr(c.getCourseName()), 28),
                    formatCredit(c.getCourseCredit()),
                    truncate(safeStr(c.getCourseTeacher()), 8),
                    truncate(timeLoc, 18),
                    truncate(probStr, 8),
                    truncate(scoreStr, 8));
        }
        System.out.println("========================================================\n");
    }

    private static String formatCredit(double credit) {
        if (Double.isNaN(credit) || credit < 0) {
            return "-";
        }
        if(credit == (long)credit) {
        	return String.valueOf((long)credit);
        }
        return String.valueOf(credit);
    }
   private static String safeStr(String s) {
    	return s == null ? " " : s.trim();	
    	}
   private static String truncate(String s, int maxLen) {
       	if(s == null || maxLen <= 0){
       		return "";
       	}
       	if(s.length() <= maxLen) {
       		return s;
       	}
       	if(maxLen == 1) {
       		return "...";
       	}
       	return s.substring(0, maxLen - 1)+ "...";
        
    }
}
