package src;
public class Course {
    
    private int seq;              // 序號
    private String code;          // 科目代號
    private String name;          // 課名
    private double credit;        // 學分
    private String teacher;       // 老師
    private String time;          // 上課時間
    private String location;      // 教室
    private String status;        // 狀態
    private int quota;            // 名額
    private int applicants;       // 目前登記人數
    private String identity;      // 身分別
    private Double probability;   // 選上機率
    private Double score;         // 綜合分數

    public Course(int seq, String code, String name, double credit,
                  String teacher, String time, String location,
                  String status, int quota, int applicants, String identity) {
        this.seq = seq;
        this.code = code;
        this.name = name;
        this.credit = credit;
        this.teacher = teacher;
        this.time = time;
        this.location = location;
        this.status = status;
        this.quota = quota;
        this.applicants = applicants;
        this.identity = identity;
        this.probability = null;
        this.score = null;
    }

    public int getCourseSeq() { return seq; }
    public String getCourseCode() { return code; }
    public String getCourseName() { return name; }
    public double getCourseCredit() { return credit; }
    public String getCourseTeacher() { return teacher; }
    public String getCourseTime() { return time; }
    public String getCourseLocation() { return location; }
    public String getCourseStatus() { return status; }
    public int getCourseQuota() { return quota; }
    public int getCourseApplicants() { return applicants; }
    public String getCourseIdentity() { return identity; }
    public Double getProbability() { return probability; }   
    public Double getScore() { return score; }              

    public void setCourseSeq(int seq) { this.seq = seq; }
    public void setCourseCode(String code) { this.code = code; }
    public void setCourseName(String name) { this.name = name; }
    public void setCourseCredit(double credit) { this.credit = credit; }
    public void setCourseTeacher(String teacher) { this.teacher = teacher; }
    public void setCourseTime(String time) { this.time = time; }
    public void setCourseLocation(String location) { this.location = location; }
    public void setCourseStatus(String status) { this.status = status; }
    public void setCourseQuota(int quota) { this.quota = quota; }
    public void setCourseApplicants(int applicants) { this.applicants = applicants; }
    public void setCourseIdentity(String identity) { this.identity = identity; }
    public void setProbability(Double probability) { this.probability = probability; }
    public void setScore(Double score) { this.score = score; }

    // ===== 科目代號相同就視為同一門課 =====
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Course)) return false;
        return code.equals(((Course) obj).code);
    }

    @Override
    public int hashCode() { return code.hashCode(); }

    
}