package ui;
import model.Course;
import service.CourseService;
import javax.swing.*;

public class CourseForm extends CrudForm<Course> {
    private final JTextField name = new JTextField(), code = new JTextField(), credit = new JTextField(),
            teacher = new JTextField(), semester = new JTextField();

    public CourseForm(CourseService s) {
        super(s, "Course", "ID", "Name", "Code", "Credit", "Instructor", "Semester");
        field("Course name", name); field("Course code", code); field("Credit", credit);
        field("Instructor", teacher); field("Semester", semester);
        refresh();
    }
    @Override protected Course read() {
        double value;
        try { value = Double.parseDouble(credit.getText().trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Credit must be a number."); }
        return new Course(id.getText().trim(), name.getText().trim(), code.getText().trim(), value,
                teacher.getText().trim(), semester.getText().trim());
    }
    @Override protected void show(Course c) {
        name.setText(c.getCourseName()); code.setText(c.getCourseCode()); credit.setText("" + c.getCredit());
        teacher.setText(c.getInstructorName()); semester.setText(c.getSemester());
    }
    @Override protected void clear() {
        for (JTextField f : new JTextField[]{name, code, credit, teacher, semester}) f.setText("");
    }
    @Override protected Object[] row(Course c) {
        return new Object[]{c.getCourseId(), c.getCourseName(), c.getCourseCode(), c.getCredit(),
                c.getInstructorName(), c.getSemester()};
    }
}
