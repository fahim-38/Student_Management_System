package ui;
import enums.Gender;
import enums.StudentStatus;
import model.*;
import service.StudentService;
import util.Date;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class StudentForm extends CrudForm<Student> {
    private final JTextField name = new JTextField(), email = new JTextField(), phone = new JTextField(),
            dept = new JTextField(), address = new JTextField();
    private final JRadioButton[] genders = new JRadioButton[Gender.values().length];
    private final DatePicker dob = new DatePicker(), admitted = new DatePicker();
    private final JComboBox<StudentStatus> status = new JComboBox<>(StudentStatus.values());

    public StudentForm(StudentService s) {
        super(s, "Student", "ID", "Name", "Email", "Phone", "Gender", "Birth date", "Department", "Address", "Admitted", "Status");
        field("Full name", name); field("Email", email); field("Phone", phone);
        JPanel radios = new JPanel(new GridLayout(1, 0));
        ButtonGroup group = new ButtonGroup();
        for (Gender g : Gender.values()) {
            JRadioButton r = new JRadioButton(g.name(), g.ordinal() == 0);
            genders[g.ordinal()] = r;
            group.add(r);
            radios.add(r);
        }
        field("Gender", radios); field("Date of birth", dob); field("Department", dept);
        field("Address", address); field("Admission date", admitted); field("Status", status);
        refresh();
    }
    @Override protected Student read() {
        Gender gender = Gender.MALE;
        for (Gender g : Gender.values()) if (genders[g.ordinal()].isSelected()) gender = g;
        return new Student(id.getText().trim(), name.getText().trim(), email.getText().trim(), phone.getText().trim(),
                gender, dob.getDate(), dept.getText().trim(), address.getText().trim(), admitted.getDate(),
                (StudentStatus) status.getSelectedItem());
    }
    @Override protected void show(Student s) {
        name.setText(s.getFullName()); email.setText(s.getEmail()); phone.setText(s.getPhoneNumber());
        genders[s.getGender().ordinal()].setSelected(true);
        dob.setDate(s.getDateOfBirth()); dept.setText(s.getDepartment()); address.setText(s.getAddress());
        admitted.setDate(s.getAdmissionDate()); status.setSelectedItem(s.getStudentStatus());
    }
    @Override protected void clear() {
        for (JTextField f : new JTextField[]{name, email, phone, dept, address}) f.setText("");
        genders[0].setSelected(true);
        dob.setDate(LocalDate.now()); admitted.setDate(LocalDate.now());
        status.setSelectedIndex(0);
    }
    @Override protected Object[] row(Student s) {
        return new Object[]{s.getStudentId(), s.getFullName(), s.getEmail(), s.getPhoneNumber(), s.getGender(),
                Date.format(s.getDateOfBirth()), s.getDepartment(), s.getAddress(),
                Date.format(s.getAdmissionDate()), s.getStudentStatus()};
    }
}
