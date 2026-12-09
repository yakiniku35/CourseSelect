import java.util.ArrayList;
import java.util.Scanner;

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
	        
	        courseList.printTable(courses, false);

	        System.out.println("=== 衝堂課程檢查 ===");
	        String conflictReport = courseConflict.findConflicts(courses);
	        if (conflictReport == null || conflictReport.trim().isEmpty()) {
	            System.out.println("目前選課清單中沒有衝堂的課程。");
	        } else {
	                System.out.println(conflictReport.trim());
	        }
	        System.out.println();

	        double[]interests = new double[courses.size()];
	        System.out.println("請依序輸入每堂課的興趣分數（最低 1 分，最高 10 分，可用空白或換行分隔）：");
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
	        courseList.printTable(courses, true);
	        scanner.close();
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



       
