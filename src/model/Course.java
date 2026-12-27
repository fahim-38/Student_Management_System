package model;
import java.io.Serializable;
import java.time.LocalDate;

public class Course implements Serializable, Entity {
    private static final long serialVersionUID = 1L;
    private String courseId;
    private String courseName;
    private String courseCode;
    private double credit;
    private String instructorName;
    private String semester;

    public Course(String courseId, String courseName, String courseCode, double credit, String instructorName, String semester) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credit = credit;
        this.instructorName = instructorName;
        this.semester = semester;
    }

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public double getCredit() { return credit; }
    public void setCredit(double credit) { this.credit = credit; }
    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    @Override public String getId() { return courseId; }
    @Override public String toString() { return courseCode + " - " + courseName; }
}
