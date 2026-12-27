package service;
import serialization.DataFiles;
import model.Student;
import util.ValidationUtil;
import java.time.LocalDate;

public class StudentService extends Service<Student> {
    private EnrollmentService enrollments;
    public StudentService() { super(DataFiles.STUDENTS); }
    public void link(EnrollmentService e) { enrollments = e; }

    @Override protected void validate(Student s) {
        ValidationUtil.required(s.getStudentId(), s.getFullName(), s.getEmail(), s.getPhoneNumber(), s.getDepartment(), s.getAddress());
        ValidationUtil.check(ValidationUtil.isEmail(s.getEmail()), "Invalid email address.");
        ValidationUtil.check(s.getDateOfBirth().isBefore(LocalDate.now()), "Date of birth must be in the past.");
        ValidationUtil.check(s.getAdmissionDate().isAfter(s.getDateOfBirth()), "Admission date must be after birth date.");
    }
    @Override protected void checkDelete(String id) {
        ValidationUtil.check(enrollments.getAll().stream().noneMatch(e -> e.getStudentId().equalsIgnoreCase(id)),
                "Delete this student's enrollments first.");
    }
}
