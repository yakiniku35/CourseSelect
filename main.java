import java.util.ArrayList;
import java.util.Scanner;

public class main {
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

        // 確認組員 courseParser 的類別與方法名稱是否一致
        ArrayList<Course> courses = courseParser.parseAll(courseText);
        if (courses == null || courses.isEmpty()) {
            System.out.println("未能解析出任何有效課程，請檢查貼上的格式是否正確。");
            scanner.close();
            return;
        } 
        
        courseList.printTable(courses, false);

        // 確認組員 courseConflict 的方法簽章
        courseConflict conflictChecker = new courseConflict();
        ArrayList<String> conflicts = conflictChecker.findConflict(courses);
        System.out.println("=== 衝堂課程檢查 ===");
        if (conflicts == null || conflicts.isEmpty()) {
            System.out.println("目前選課清單中沒有衝堂的課程。");
        } else {
            for (String msg : conflicts) {
                System.out.println(msg);
            }
        }
        System.out.println();

        double[]interests = new double[courses.size()];
        System.out.println("請依序輸入每堂課的興趣分數（最低 1 分，最高 10 分，可用空白或換行分隔）：");
        for (int i = 0; i < courses.size(); i++) {
            Course c = courses.get(i);
            int interest = readInterestScore(scanner, c.getCourseName());
            interest[i] = interest;
        }

        ArrayList<String>warning = ProbabilityCalculator.fillAll(courses);
        if(warnings != null && !warnings.isEmpty()){
            System.out.println("\n=== 課程狀態提醒 ===");
            for(String warning : warnings){
                System.out.println(warning);
            }
        ScoreCalculator.fillAll(courses, interests);

        courseSorter sorter = new courseSorter();
        sorter.sortByScore(courses); // 請依組員實際方法名稱調整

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
