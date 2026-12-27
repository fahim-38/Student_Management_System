package model;
import enums.Gender;
import enums.StudentStatus;
import java.io.Serializable;
import java.time.LocalDate;

public class Student implements Serializable, Entity {
    private static final long serialVersionUID = 1L;
    private String studentId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Gender gender;
    private LocalDate dateOfBirth;
    private String department;
    private String address;
    private LocalDate admissionDate;
    private StudentStatus studentStatus;

    public Student(String studentId, String fullName, String email, String phoneNumber, Gender gender, LocalDate dateOfBirth, String department, String address, LocalDate admissionDate, StudentStatus studentStatus) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.department = department;
        this.address = address;
        this.admissionDate = admissionDate;
        this.studentStatus = studentStatus;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public LocalDate getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDate admissionDate) { this.admissionDate = admissionDate; }
    public StudentStatus getStudentStatus() { return studentStatus; }
    public void setStudentStatus(StudentStatus studentStatus) { this.studentStatus = studentStatus; }
    @Override public String getId() { return studentId; }
    @Override public String toString() { return studentId + " - " + fullName; }
}
