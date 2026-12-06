public class courseParser {

    // 8	405898001	資料結構與演算法Data Structures and Algorithms	3.0選	許志堅	113
    // 一D56 / mon13-16 / 大智190101	正常	100	151	外院

    public static void main(String[] args){
        String s = "3.0選";
        System.out.println(parseCredits(s));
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
     * turn String score to Double score
     * @param s score in String
     * @return score in Double
     */
    public static double parseCredits(String s) {
        String creditInText = s.trim();
        int end = 0;
        while (end < creditInText.length() && (Character.isDigit(creditInText.charAt(end))
        || creditInText.charAt(end) == '.')) {
    end++;
        }
        return Double.parseDouble(creditInText.substring(0, end));
    }
}

