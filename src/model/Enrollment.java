package model;
import enums.EnrollmentStatus;
import java.io.Serializable;
import java.time.LocalDate;

public class Enrollment implements Serializable, Entity {
    private static final long serialVersionUID = 1L;
    private String enrollmentId;
    private String studentId;
    private String courseId;
    private LocalDate enrollmentDate;
    private String academicYear;
    private String semester;
    private EnrollmentStatus enrollmentStatus;
    private String grade;

    public Enrollment(String enrollmentId, String studentId, String courseId, LocalDate enrollmentDate, String academicYear, String semester, EnrollmentStatus enrollmentStatus, String grade) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.academicYear = academicYear;
        this.semester = semester;
        this.enrollmentStatus = enrollmentStatus;
        this.grade = grade;
    }

    public String getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(String enrollmentId) { this.enrollmentId = enrollmentId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    public EnrollmentStatus getEnrollmentStatus() { return enrollmentStatus; }
    public void setEnrollmentStatus(EnrollmentStatus enrollmentStatus) { this.enrollmentStatus = enrollmentStatus; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    @Override public String getId() { return enrollmentId; }
    @Override public String toString() { return enrollmentId; }
}
