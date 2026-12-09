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

        String[] headers = {"序號", "科目代號", "科目名稱", "學分", "教師", "上課時間/地點", "機率", "分數"};
        int[] widths = {3, 10, 28, 4, 8, 22, 7, 7};
        boolean[] rightAlign = {true, false, false, true, false, false, true, true};

        System.out.println();
        System.out.println(border('┌', '┬', '┐', widths));
        System.out.println(row(headers, widths, new boolean[headers.length]));
        System.out.println(border('├', '┼', '┤', widths));

        for (Course c : courses) {
            if (c == null) {
                continue;
            }

            String probStr = showCalculated ? formatPercentage(c.getProbability()) : "-";
            String scoreStr = showCalculated ? formatScore(c.getScore()) : "-";
            String timeLoc = safeStr(c.getCourseTime()) + " / " + safeStr(c.getCourseLocation());

            String[] cells = {
                String.valueOf(c.getCourseSeq()),
                safeStr(c.getCourseCode()),
                safeStr(c.getCourseName()),
                formatCredit(c.getCourseCredit()),
                safeStr(c.getCourseTeacher()),
                timeLoc,
                probStr,
                scoreStr
            };
            System.out.println(row(cells, widths, rightAlign));
        }
        System.out.println(border('└', '┴', '┘', widths));
        System.out.println();
    }

    private static String border(char left, char mid, char right, int[] widths) {
        StringBuilder sb = new StringBuilder();
        sb.append(left);
        for (int i = 0; i < widths.length; i++) {
            sb.append("─".repeat(widths[i] + 2));
            sb.append(i < widths.length - 1 ? mid : right);
        }
        return sb.toString();
    }

    private static String row(String[] cells, int[] widths, boolean[] rightAlign) {
        StringBuilder sb = new StringBuilder("│");
        for (int i = 0; i < cells.length; i++) {
            String text = truncate(cells[i], widths[i]);
            String pad = " ".repeat(widths[i] - displayWidth(text));
            sb.append(' ').append(rightAlign[i] ? pad + text : text + pad).append(" │");
        }
        return sb.toString();
    }

    private static int charWidth(int cp) {
        boolean wide = (cp >= 0x1100 && cp <= 0x115F)
                || (cp >= 0x2E80 && cp <= 0xA4CF)
                || (cp >= 0xAC00 && cp <= 0xD7A3)
                || (cp >= 0xF900 && cp <= 0xFAFF)
                || (cp >= 0xFE30 && cp <= 0xFE6F)
                || (cp >= 0xFF00 && cp <= 0xFF60)
                || (cp >= 0xFFE0 && cp <= 0xFFE6);
        return wide ? 2 : 1;
    }

    private static int displayWidth(String s) {
        int width = 0;
        for (int i = 0; i < s.length(); ) {
            int cp = s.codePointAt(i);
            width += charWidth(cp);
            i += Character.charCount(cp);
        }
        return width;
    }

    private static String formatCredit(double credit) {
        if (Double.isNaN(credit) || credit < 0) {
            return "-";
        }
        if (credit == (long) credit) {
            return String.valueOf((long) credit);
        }
        return String.valueOf(credit);
    }

    private static String safeStr(String s) {
        return s == null ? "" : s.trim(); // 已修改:改回空字串 ""，避免多餘空白
    }

    // 依顯示欄寬截斷，過長時以「…」結尾
    private static String truncate(String s, int maxWidth) {
        if (s == null || maxWidth <= 0) {
            return "";
        }
        if (displayWidth(s) <= maxWidth) {
            return s;
        }
        StringBuilder sb = new StringBuilder();
        int width = 0;
        for (int i = 0; i < s.length(); ) {
            int cp = s.codePointAt(i);
            int w = charWidth(cp);
            if (width + w > maxWidth - 1) {
                break;
            }
            sb.appendCodePoint(cp);
            width += w;
            i += Character.charCount(cp);
        }
        return sb.append('…').toString();
    }
} - 1)+ "...";
        
    }
}
