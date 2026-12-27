package service;
import serialization.DataFiles;
import model.Enrollment;
import util.ValidationUtil;

public class EnrollmentService extends Service<Enrollment> {
    private final StudentService students;
    private final CourseService courses;
    public EnrollmentService(StudentService s, CourseService c) {
        super(DataFiles.ENROLLMENTS);
        students = s;
        courses = c;
    }
    @Override protected void validate(Enrollment e) {
        ValidationUtil.required(e.getEnrollmentId(), e.getAcademicYear(), e.getSemester());
        ValidationUtil.check(students.exists(e.getStudentId()), "Student does not exist.");
        ValidationUtil.check(courses.exists(e.getCourseId()), "Course does not exist.");
        ValidationUtil.check(getAll().stream().noneMatch(x -> !x.getId().equalsIgnoreCase(e.getId())
                && x.getStudentId().equals(e.getStudentId()) && x.getCourseId().equals(e.getCourseId())
                && x.getAcademicYear().equalsIgnoreCase(e.getAcademicYear())
                && x.getSemester().equalsIgnoreCase(e.getSemester())), "Already enrolled in this course for this term.");
    }
}
