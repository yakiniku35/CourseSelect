import java.util.ArrayList;

/**
 * 課程文字解析器。
 * 將從學校選課系統複製下來的文字（一門課佔兩行、欄位以 Tab 分隔），
 * 解析成課程資料。
 */
public class CourseParser {

    /**
     * 將字串轉成整數，轉換前會先去除前後空白（含全形空白）。
     *
     * @param s 要轉換的字串
     * @return 轉換後的整數；若 s 為 null 或格式不是整數，回傳 -1
    */
    public static int toInt(String s) {
        if (s == null) {
            return -1;
        }
        int foo;
        try {
            foo = Integer.parseInt(s.strip());
        } 
        catch (NumberFormatException e) {
            foo = -1;
        }
        return foo;
    }

    /**
    * 從學分欄位取出學分數，例如 "3.0選" 會得到 3.0。
    * 從字串開頭起，只讀取連續的數字與小數點，其餘文字（如「選」「群」「必」）會被忽略。
    *
    * @param s 學分欄位的原始字串
    * @return 學分數（double）；若 s 為 null 或開頭不是數字，回傳 -1.0
    */
    public static double parseToCredits(String s) {
        if (s == null) {
            return -1.0;
        }
        String creditInText = s.strip();
        int end = 0;
        while (end < creditInText.length() && (Character.isDigit(creditInText.charAt(end)) || creditInText.charAt(end) == '.')) {
            end++;
        }
        if (end == 0) {
            return -1.0;
        }
        try {
            return Double.parseDouble(creditInText.substring(0, end));
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }

    /**
    * 判斷該行是否為一門課的第一行。
    * 條件：去除前後空白後以 Tab 分割，共有 6 欄，且第 0 欄（序號）為正整數。
    * 第二行的第 0 欄是時間地點（例如 "一D56 / mon13-16 / 大智190101"），
    * 無法轉成整數，因此不會被誤判。
    *
    * @param line 單行文字
    * @return 符合課程第一行特徵則回傳 true；null、空白行或其他情況回傳 false
    */
    public static boolean isCourseFirstLine(String line) {
        if (line == null || line.strip().isEmpty()) {
            return false;
        }
        String[] parts = line.strip().split("\t",-1);
        return parts.length == 6 && toInt(parts[0].strip()) > 0;
    }



    /**
     * 將一門課的兩行文字解析成一筆課程資料。
     * <p>
     * 第一行欄位（Tab 分隔，共 6 欄）：序號、科目代號、課名（中英文合併）、學分、教師、開課系級（不使用）。<br>
     * 第二行欄位（Tab 分隔）：時間地點、狀態、名額、申請人數、身分別。<br>
     * 時間地點格式為「一D56 / mon13-16 / 大智190101」，其中斜線前的「一D56」為上課時段前綴，不使用，
     * 只取「時間（mon13-16）」與「地點（大智190101）」。
     * 
     * @param line1 課程的第一行文字
     * @param line2 課程的第二行文字
     * @return 解析成功的 Course 物件；若任一參數為 null、欄位數量不足
     *         或時間地點格式不符，回傳 null
     */
    public static Course parseTwoLine(String line1, String line2) {
        if (line1 == null || line2 == null) {
            return null;
        }
        String[] p1 = line1.strip().split("\t", -1);

        // strip() 會移除行尾的 Tab 與全形空白，p2 通常剛好為 5 欄：
        // // [0]時間地點 [1]狀態 [2]名額 [3]申請人數 [4]身分別
        String[] p2 = line2.strip().split("\t", -1);

        if (p1.length != 6 || p2.length < 5) { // 第一行應有 6 欄
            return null;
        }

        for (int i = 0; i < p1.length; i++) {
            p1[i] = p1[i].strip();
        }
        for (int i = 0; i < p2.length; i++) {
            p2[i] = p2[i].strip();
        }

        String[] timeLocParts = p2[0].split("/", -1);
        if (timeLocParts.length < 3) {
            return null;
        }

        // 時間地點：一D56 / mon13-16 / 大智190101
        // 這裡取「時間」與「地點」，前綴的「一D56」不使用
        String time = timeLocParts[1].strip(); // mon13-16
        String location = timeLocParts[2].strip(); // 大智190101

        int seq = toInt(p1[0]);
        double credit = parseToCredits(p1[3]);
        int quota = toInt(p2[2]);
        int application = toInt(p2[3]);

        if (seq < 0 || credit < 0 || quota < 0 || application < 0) {
            return null;
        }

        return new Course(seq, p1[1], p1[2], credit,
            p1[4], time, location,
            p2[1], quota, application, p2[4]);
        // 回傳 course 物件
    }


    /**
     * 將整段課程文字解析成課程清單。
     * <p>
     * 文字會先依換行切成多行。遇到課程第一行時，會與下一行一起交給
     * {@link #parseTwoLine} 解析，並跳過該下一行；解析失敗的資料會被略過。
     *
     * @param text 從選課系統複製的完整文字（每門課兩行）
     * @return 解析成功的課程清單；若 text 為 null 或沒有任何有效課程，回傳空的清單
     */
    public static ArrayList<Course> parseAll(String text) {
        if (text == null) {
            return new ArrayList<>();
        }
        ArrayList<Course> result = new ArrayList<>();
        String[] lines = text.split("\\R");
        for (int i = 0; i < lines.length; i++) {
            if (isCourseFirstLine(lines[i]) && i + 1 < lines.length) {
                Course course = parseTwoLine(lines[i], lines[i+1]);
                if (course != null) {
                    result.add(course);
                }
                i++; // 第二行已由 parseTwoLine 處理，跳過它，避免被當成下一門課的第一行
            }
        }

        return result;
    }
}

