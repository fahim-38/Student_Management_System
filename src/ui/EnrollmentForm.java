package ui;
import enums.EnrollmentStatus;
import model.*;
import service.*;
import util.Date;
import javax.swing.*;
import java.time.LocalDate;

public class EnrollmentForm extends CrudForm<Enrollment> {
    private final StudentService students;
    private final CourseService courses;
    private final JComboBox<Student> student = new JComboBox<>();
    private final JComboBox<Course> course = new JComboBox<>();
    private final DatePicker date = new DatePicker();
    private final JTextField year = new JTextField(), semester = new JTextField(), grade = new JTextField();
    private final JComboBox<EnrollmentStatus> status = new JComboBox<>(EnrollmentStatus.values());

    public EnrollmentForm(EnrollmentService s, StudentService st, CourseService co) {
        super(s, "Enrollment", "ID", "Student ID", "Course ID", "Date", "Year", "Semester", "Status", "Grade");
        students = st; courses = co;
        field("Student", student); field("Course", course); field("Enrollment date", date);
        field("Academic year", year); field("Semester", semester); field("Status", status); field("Grade", grade);
        refresh();
    }
    @Override public void refresh() {
        super.refresh();
        if (students == null) return;
        student.removeAllItems(); course.removeAllItems();
        students.getAll().forEach(student::addItem);
        courses.getAll().forEach(course::addItem);
    }
    @Override protected Enrollment read() {
        Student s = (Student) student.getSelectedItem();
        Course c = (Course) course.getSelectedItem();
        if (s == null || c == null) throw new IllegalArgumentException("Add a student and a course first.");
        return new Enrollment(id.getText().trim(), s.getStudentId(), c.getCourseId(), date.getDate(),
                year.getText().trim(), semester.getText().trim(),
                (EnrollmentStatus) status.getSelectedItem(), grade.getText().trim());
    }
    @Override protected void show(Enrollment e) {
        students.getAll().stream().filter(s -> s.getId().equals(e.getStudentId())).forEach(student::setSelectedItem);
        courses.getAll().stream().filter(c -> c.getId().equals(e.getCourseId())).forEach(course::setSelectedItem);
        date.setDate(e.getEnrollmentDate()); year.setText(e.getAcademicYear()); semester.setText(e.getSemester());
        status.setSelectedItem(e.getEnrollmentStatus()); grade.setText(e.getGrade());
    }
    @Override protected void clear() {
        date.setDate(LocalDate.now()); year.setText(""); semester.setText(""); grade.setText("");
        status.setSelectedIndex(0);
    }
    @Override protected Object[] row(Enrollment e) {
        return new Object[]{e.getEnrollmentId(), e.getStudentId(), e.getCourseId(), Date.format(e.getEnrollmentDate()),
                e.getAcademicYear(), e.getSemester(), e.getEnrollmentStatus(), e.getGrade()};
    }
}
