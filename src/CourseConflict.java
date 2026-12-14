package src;
import java.util.ArrayList;
public class CourseConflict {

	    public static boolean hasConflict(Course a, Course b) {
	        String timeA = a.getCourseTime();
	        String timeB = b.getCourseTime();
	        if (timeA == null || timeB == null) return false;

	        String[] slotsA = timeA.trim().split("\\s+");
	        String[] slotsB = timeB.trim().split("\\s+");

	        for (String sa : slotsA) {
	            for (String sb : slotsB) {
	                if (slotsConflict(sa, sb)) return true;
	            }
	        }
	        return false;
	    }

	    /** 判斷兩個時段（例如 "一D56" 與 "一678"）是否衝堂 */
	    private static boolean slotsConflict(String sa, String sb) {
	        if (sa.length() < 2 || sb.length() < 2) return false;   // 格式不對就當作沒衝堂
	        if (sa.charAt(0) != sb.charAt(0)) return false;         // 星期不同，不可能衝堂

	        String periodsA = sa.substring(1);                      // 去掉星期，剩節次
	        String periodsB = sb.substring(1);
	        for (int i = 0; i < periodsA.length(); i++) {
	            if (periodsB.indexOf(periodsA.charAt(i)) >= 0) {    // 有一個節次重複
	                return true;
	            }
	        }
	        return false;
	    }

	    /** 找出所有衝堂的組合，回傳可以直接印出的文字 */
	    public static String findConflicts(ArrayList<Course> courses) {
	        StringBuilder sb = new StringBuilder();
	        int count = 0;

	        for (int i = 0; i < courses.size(); i++) {
	            for (int j = i + 1; j < courses.size(); j++) {      // j 從 i+1 開始，每一對只檢查一次
	                Course a = courses.get(i);
	                Course b = courses.get(j);
	                if (hasConflict(a, b)) {
	                    count++;
	                    sb.append(count).append(". ")
	                      .append(a.getCourseName()).append("（").append(a.getCourseTime()).append("）")
	                      .append(" 與 ")
	                      .append(b.getCourseName()).append("（").append(b.getCourseTime()).append("）")
	                      .append(" 衝堂\n");
	                }
	            }
	        }

	        if (count == 0) return "沒有衝堂\n";
	        return "共 " + count + " 組衝堂：\n" + sb;
	    }
	}

