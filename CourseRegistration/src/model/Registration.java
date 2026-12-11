package model;

public class Registration {
    private int id;
    private String studentName;
    private String courseCode;
    private String courseTitle;
    private String semester;
    private String regDate;

    public Registration(int id, String studentName, String courseCode,
                        String courseTitle, String semester, String regDate) {
        this.id = id;
        this.studentName = studentName;
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.semester = semester;
        this.regDate = regDate;
    }

    public int getId() { return id; }
    public String getStudentName() { return studentName; }
    public String getCourseCode() { return courseCode; }
    public String getCourseTitle() { return courseTitle; }
    public String getSemester() { return semester; }
    public String getRegDate() { return regDate; }
}