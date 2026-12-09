import java.util.ArrayList;
import java.util.Scanner;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

	 public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.println("請直接貼上所有選課內容：");
	        StringBuilder rawInput = new StringBuilder();
	        while (scanner.hasNextLine()) {
	            String line = scanner.nextLine();
	            if (line.isEmpty()) {
	                break;
	            }
	            rawInput.append(line).append("\n");
	        }

	        String courseText = rawInput.toString().trim();
	        if (courseText.isEmpty()) {
	            System.out.println("未偵測到選課內容，程式結束。");
	            scanner.close();
	            return;
	        }

	        ArrayList<Course> courses = new ArrayList<>();
	        String[] lines = courseText.split("\\R");
	        for(int i = 0; i < lines.length - 1; i++) {
	        	if(courseParser.isCourseFirstLine(lines[i])) {
	        		Course c = courseParser.parseTwoLine(lines[i], lines[i+1]);
	        		if(c != null) {
	        			courses.add(c);
	        		}
	        		i++;
	        	}
	        }
	        
	        if (courses.isEmpty()) {
	            System.out.println("未能解析出任何有效課程，請檢查貼上的格式是否正確。");
	            scanner.close();
	            return;
	        } 
	        
	        CourseList.printTable(courses, false);

	        System.out.println("=== 衝堂課程檢查 ===");
	        String conflictReport = buildConflictSummaryByCourse(courses);
	        if (conflictReport == null || conflictReport.trim().isEmpty()) {
	            System.out.println("目前選課清單中沒有衝堂的課程。");
	        } else {
	                System.out.println(conflictReport.trim());
	        }
	        System.out.println();

	        double[]interests = new double[courses.size()];
	        System.out.println("請依序輸入每堂課的興趣分數（最低 1 分，最高 10 分，用換行分隔）");
	        for (int i = 0; i < courses.size(); i++) {
	            Course c = courses.get(i);
	            int interest = readInterestScore(scanner, c.getCourseName());
	            interests[i] = interest;
	        }

	        ArrayList<String>warnings = ProbabilityCalculator.fillAll(courses);
	        if(warnings != null && !warnings.isEmpty()){
	            System.out.println("\n=== 課程狀態提醒 ===");
	            for(String warning : warnings){
	                System.out.println(warning);
	            }
	        }
	        
	        ScoreCalculator.fillAll(courses, interests);
	        courses = CourseSorter.sortByScore(courses);

	        System.out.println("=== 推薦志願排序結果 ===");
	        CourseList.printTable(courses, true);
	        scanner.close();
	       }
	   private static String buildConflictSummaryByCourse(List<Course> courses) {
	        if (courses == null || courses.isEmpty()) {
	            return "";
	        }

	        Map<String, Set<String>> conflictMap = new LinkedHashMap<>();

	        for (int i = 0; i < courses.size(); i++) {
	            Course a = courses.get(i);
	            if (a == null) {
	                continue;
	            }
	            String nameA = safeCourseName(a);

	            for (int j = 0; j < courses.size(); j++) {
	                if (i == j) {
	                    continue;
	                }
	                Course b = courses.get(j);
	                if (b == null) {
	                    continue;
	                }
	                if (courseConflict.hasConflict(a, b)) {
	                    conflictMap.computeIfAbsent(nameA, k -> new LinkedHashSet<>())
	                            .add(safeCourseName(b));
	                }
	            }
	        }

	        if (conflictMap.isEmpty()) {
	            return "";
	        }

	        StringBuilder sb = new StringBuilder();
	        for (Map.Entry<String, Set<String>> entry : conflictMap.entrySet()) {
	            sb.append(entry.getKey())
	                    .append(" 與 ")
	                    .append(String.join("、", entry.getValue()))
	                    .append(" 相衝突\n");
	        }
	        return sb.toString();
	    }

	    private static String safeCourseName(Course c) {
	        String name = c.getCourseName();
	        return (name == null || name.trim().isEmpty()) ? "(未命名課程)" : name.trim();
	    } 

	    private static int readInterestScore(Scanner scanner, String courseName) {
	        while (true) {
	            System.out.print("「" + courseName + "」興趣分數 (1-10)：");
	            if (scanner.hasNextInt()) {
	                int val = scanner.nextInt();
	                scanner.nextLine(); 
	                if (val >= 1 && val <= 10) {
	                    return val;
	                }
	            } else {
	                scanner.nextLine(); 
	            }
	            System.out.println("輸入無效，請輸入 1 到 10 之間的整數。");
	        }
	    }
}
