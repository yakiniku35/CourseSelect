import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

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
        System.out.println(Arrays.toString(parseTwoLine("8\\t405898001\\t資料結構與演算法Data Structures and Algorithms\\t3.0選\\t許志堅\\t113\\n", "\"一D56 / mon13-16 / 大智190101\\t正常\\t100\\t151\\t外院\\t\\t\\t　\\n\"")));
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
     * turn String to Int
     * @param s String parameter
     * @return foo
     * @throws NumberFormatException 當程式嘗試把「格式不符的字串」轉成數值型別
     */
    public static int toInt(String s) {
        int foo;
        try {
            foo = Integer.parseInt(s);
        } 
        catch (NumberFormatException e) {
            foo = -1;
        }
        return foo;
    }

    /**
     * turn String score into int score
     * @param s String score
     * @return int score
     */
    public static double parseCredits(String s) {
        String creditInText = s.trim();
        int end = 0;
        while (end < creditInText.length() && (Character.isDigit(creditInText.charAt(end)) || creditInText.charAt(end) == '.')) {
            end++;
        }
        return Double.parseDouble(creditInText.substring(0, end));
    }

    /**
     * 
     * @param line
     * @return true if have 6 elements
     */
    public static boolean isCourseFirstLine(String line) {
        if (line == null || line.strip().isEmpty()) {
            return false;
        }
        String[] parts = line.strip().split("\t",-1);
        return parts.length == 6;
    }

    public static String[] parseTwoLine(String line1, String line2) {
        String[] p1 = line1.split("\t");
        String[] p2 = line2.split("\t",-1);
        String[] parts = p2[0].split("\t",-1);
        List<String> newList = new ArrayList<>(); // p1.length + p2.length...
        newList.addAll(Arrays.asList(p1)); // addAll() 需要傳入 Collection，但 p1 是陣列。若 newList 是 List<String>，可用 Arrays.asList(p1) 包裝
        // newList.addAll(Arrays.asList(p2));
        newList.addAll(Arrays.asList(parts));
        // newList.addAll(Arrays.asList(;p2).subList(1, p2.length));
        return newList.toArray(new String[0]);


        
        // 切開並檢查長度：兩行各自 split("\t")，欄位數不夠就 return null（避免後面 parts[5] 直接當掉）。想一想：呼叫端拿到 null 要怎麼處理？
        // 處理每個欄位前先清理：用 strip()，不要用 trim()，因為資料裡有全形空白 　。
        // 處理 time 和 location：把 line2 的第 0 欄用 split(" / ") 切開，會得到 3 段：一D56、mon13-16、大智190101。其中第 3 段就是地點。
        // 建立 Course：用組員（洪孜瑀）寫好的 constructor 或 setter 把值放進去。她的 Course 還沒給你的話，你可以先在自己的檔案裡寫一個簡單的暫時版本測試。
        // 回傳 Course 物件。
    }
}

