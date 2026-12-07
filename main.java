import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("請先輸入一行「取消」（若要中止請依提示操作）：");
        String cancelLine = scanner.nextLine().trim();
        if (cancelLine.isEmpty()) {
            System.out.println("提醒：請先輸入一行「取消」再貼上選課清單。");
        }

        System.out.println("請直接貼上所有選課內容（提示：請從「最後一堂課」開始複製貼上，輸入空行結束輸入）：");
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
        courseParser parser = new courseParser();
        ArrayList<Course> courses = parser.parseAll(courseText);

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

        System.out.println("請依序輸入每堂課的興趣分數（最低 1 分，最高 10 分，可用空白或換行分隔）：");
        for (int i = 0; i < courses.size(); i++) {
            Course c = courses.get(i);
            int interest = readInterestScore(scanner, c.getName());
            // 假設 Course 有 setInterest 或透過 scoreCalculator 計算
            c.setInterest(interest);
        }

        double weight = 0.5;
        probabilityCalculator probCalc = new probabilityCalculator();
        scoreCalculator scoreCalc = new scoreCalculator();

        // 若組員有提供 fillAll 可直接呼叫
        for (Course c : courses) {
            double prob = probCalc.calculate(c); // 請依組員實際方法名稱調整
            c.setProbability(prob);

            double score = scoreCalc.calculate(c, weight); // 請依組員實際方法名稱調整
            c.setScore(score);
        }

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
