import java.util.Arrays;
import java.util.ArrayList;

/**
 * 課程文字解析器。
 * 將從學校選課系統複製下來的文字（一門課佔兩行、欄位以 Tab 分隔），
 * 解析成課程資料。
 */
public class courseParser {
    public static void main(String[] args){
        String s = "3.0選";
        System.out.println(parseCredits(s));
        String a = "8\t405898001\t資料結構與演算法Data Structures and Algorithms\t3.0選\t許志堅\t113\n" + //
                        "一D56 / mon13-16 / 大智190101\t正常\t100\t151\t外院\t\t\t　\n" + //
                        "13\t783007001\t自然語言處理Natural Language Processing\t3.0群\t紀俊男\t513\n" + //
                        "五D56 / fri13-16 / 大仁200401資科電腦室\t正常\t60\t73\t外院(非大四)\t\t\t　\n" + //
                        "1\t000603001\t民法概要Civil Law\t2.0選\t戴瑀如\t310\n" + //
                        "三34 / wed10-12 / 法學院518講堂\t正常\t80\t122\t外院(非大四)\t\t\t　\n" + //
                        "14\tZU1005011\t國際公法Public International Law\t3.0群\t陳玉潔\t313\n" + //
                        "三D56 / wed13-16 / 綜南270110\t老師異動於2025/12/23\t25\t32\t外院(非大四)\t\t\t　\n" + //
                        "4\t070252001\t歐洲人權公約與司法實踐Human Rights Conventions and Judicial Practice in Europe\t3.0選\t王士帆\t316\n" + //
                        "三78E / wed16-19 / 綜北270102\t正常\t15\t73\t外院(非大四)\t\t\t　\n" + //
                        "5\t302795001\t計算機程式設計Computer Programming\t3.0選\t蔡銘峰\t113\n" + //
                        "一D56 / mon13-16 / 商館260311\t正常\t30\t73\t外院(非大四)\t\t\t　\n" + //
                        "2\t010003001\t西洋外交史Western Diplomatic History\t3.0群\t劉蕭翔\t516\n" + //
                        "五78E / fri16-19 / 綜北270205\t正常\t70\t79\t外院(非大四)\t\t\t　\n" + //
                        "3\t070250001\t歐洲社會與歐盟政經問題European Societies and the EU's Political and Economic\t3.0選\t盧倩儀\t513\n" + //
                        "五D56 / fri13-16 / 學思040107\t正常\t10\t77\t外院(非大四)\t\t\t　\n" + //
                        "6\t401142001\t偵探社會學—推理小說賞析Sociology of Whodunit: Reading Crime Novels\t3.0群\t方孝謙\t314\n" + //
                        "三567 / wed14-17 / 大勇210405\t正常\t30\t55\t外院\t\t\t　\n" + //
                        "12\t701011001\t離散數學Discrete Mathematics\t3.0必\t張宜武\t208\n" + //
                        "二12四1 / tue08-10,thu08-09 / 大智190101\t正常\t140\t51\t外院(非大四)\t\t\t　\n" + //
                        "7\t405897001\t進階程式設計Advanced Computer Programming\t3.0選\t張景堯\t509\n" + //
                        "五234 / fri09-12 / 大勇210315\t正常\t40\t24\t外院\t\t\t　\n" + //
                        "9\t501059011\t英語語言發展史Development of the English Language\t3.0選\t鄭傳傑\t509\n" + //
                        "五234 / fri09-12 / 季陶340309\t正常\t40\t17\t本系本班(非大四)\t\t\t　\n" + //
                        "10\t501066001\t英國文學：1600至1800English Literature from 1600 to 1800\t3.0群\t吳易道\t113\n" + //
                        "一D56 / mon13-16 / 研究250206\t正常\t90\t54\t本系本班(非大四)\t\t\t　\n" + //
                        "11\t508840001\t土耳其休閒運動產業之發展Development of Leisure and Sports Industry in Turkey\t3.0選\t熊道天\t213\n" + //
                        "二D56 / tue13-16 / 道藩320218\t正常\t40\t31\t本院外系(非大四)\t\t\t　\n" + //
                        "";
        // String f = a.trim();
        // System.out.println(f);
        String[] lines = a.split("\\R");
        // System.out.println(parseTwoLine(lines[0], lines[1]));
        for (int i = 0; i < lines.length; i++) {
            System.out.println(i + ": " + isCourseFirstLine(lines[i]));
        }
        // isCourseFirstLine(a);
        // System.out.println(isCourseFirstLine(a));


    }

    /**
     * 把整個字串變成課程清單
     * @param a
     * @param b
     * @return 回傳 ArrayList<Course>
     * @throws IllegalArgumentException 當輸入數值超出預期範圍時拋出
     */
    // public static parseAll(String text) {
    //     return text;
    // }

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
    public static double parseCredits(String s) {
        if (s == null) {
            return -1.0;
        }
        String creditInText = s.trim();
        int end = 0;
        // parseCredits：輸入開頭不是數字時（end == 0）還是會丟例外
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
    * 第一行欄位：序號、課號、課名（中英文合併）、學分、教師、（上課時段前綴，不使用）。<br>
    * 第二行欄位：時間地點（以 " / " 分隔）、狀態、名額、申請人數、身分別。
    *
    * @param line1 課程的第一行文字
    * @param line2 課程的第二行文字
    * @return 解析成功的 Course 物件；若任一參數為 null、欄位數量不足
    *         或時間地點格式不符，回傳 null
    */
    public static String parseTwoLine(String line1, String line2) {
        if (line1 == null || line2 == null) {
            return null;
        }
        String[] p1 = line1.split("\t");
        String[] p2 = line2.split("\t",-1);

        if (p1.length < 5 || p2.length < 5) { // p1 不存113
            return null;
        }

        for (int i = 0; i < p1.length; i++) {
            p1[i] = p1[i].strip();
        }

        String[] timeLocParts = p2[0].split("/", -1);
        if (timeLocParts.length < 3) {
            return null;
        }

        String period = timeLocParts[0].strip(); // 一D56
        String time = timeLocParts[1].strip(); // mon13-16
        String location = timeLocParts[2].strip(); // 大智190101

        for (int i = 1; i < p2.length; i++) {
            p2[i] = p2[i].strip();
        }

        return period; // test
        // Course course = new Course();
        // return course;
        // 回傳 course 物件
    }
}

