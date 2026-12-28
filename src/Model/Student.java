package Model;

import java.time.LocalDate;

public class Student {

    private int studentId;
    private String registerNumber;
    private String studentName;
    private String email;
    private String phone;
    private String gender;
    private LocalDate dateOfBirth;
    private String address;
    private LocalDate admissionDate;
    private int departmentId;
    private int courseId;

    public Student(int studentId, String registerNumber,
                   String studentName, String email,
                   String phone, String gender,
                   LocalDate dateOfBirth, String address,
                   LocalDate admissionDate,
                   int departmentId, int courseId) {

        this.studentId = studentId;
        this.registerNumber = registerNumber;
        this.studentName = studentName;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.admissionDate = admissionDate;
        this.departmentId = departmentId;
        this.courseId = courseId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getRegisterNumber() {
        return registerNumber;
    }

    public void setRegisterNumber(String registerNumber) {
        this.registerNumber = registerNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId +
               "\nRegister Number: " + registerNumber +
               "\nStudent Name: " + studentName +
               "\nEmail: " + email +
               "\nPhone: " + phone +
               "\nGender: " + gender +
               "\nDate of Birth: " + dateOfBirth +
               "\nAddress: " + address +
               "\nAdmission Date: " + admissionDate +
               "\nDepartment ID: " + departmentId +
               "\nCourse ID: " + courseId;
    }
}