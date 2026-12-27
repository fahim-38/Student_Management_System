package service;
import serialization.DataFiles;
import model.Course;
import util.ValidationUtil;

public class CourseService extends Service<Course> {
    private EnrollmentService enrollments;
    public CourseService() { super(DataFiles.COURSES); }
    public void link(EnrollmentService e) { enrollments = e; }

    @Override protected void validate(Course c) {
        ValidationUtil.required(c.getCourseId(), c.getCourseName(), c.getCourseCode(), c.getInstructorName(), c.getSemester());
        ValidationUtil.check(c.getCredit() > 0, "Credit must be positive.");
    }
    @Override protected void checkDelete(String id) {
        ValidationUtil.check(enrollments.getAll().stream().noneMatch(e -> e.getCourseId().equalsIgnoreCase(id)),
                "Delete this course's enrollments first.");
    }
}
