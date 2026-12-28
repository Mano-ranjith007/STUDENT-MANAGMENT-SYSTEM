package Manager;

import DAO.StudentDAO;
import Model.Student;
import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    private StudentDAO studentDAO = new StudentDAO();

    // Constructor
    public StudentManager() {

        students = studentDAO.getAllStudents();

        System.out.println("Total students loaded into ArrayList: "
                + students.size());
    }

    // Validate student
    public boolean validateStudent(Student student) {

        if (student.getRegisterNumber() == null ||
                student.getRegisterNumber().trim().isEmpty()) {

            System.out.println("Register number cannot be empty!");
            return false;
        }

        if (student.getStudentName() == null ||
                student.getStudentName().trim().isEmpty()) {

            System.out.println("Student name cannot be empty!");
            return false;
        }

        if (!student.getStudentName().matches("[a-zA-Z ]+")) {

            System.out.println("Student name must contain only letters!");
            return false;
        }

        if (student.getEmail() == null ||
                !student.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            System.out.println("Invalid email address!");
            return false;
        }

        if (student.getPhone() == null ||
                !student.getPhone().matches("[0-9]{10}")) {

            System.out.println("Phone number must contain exactly 10 digits!");
            return false;
        }

        if (student.getGender() == null ||
                !(student.getGender().equalsIgnoreCase("Male") ||
                        student.getGender().equalsIgnoreCase("Female") ||
                        student.getGender().equalsIgnoreCase("Other"))) {

            System.out.println("Invalid gender!");
            return false;
        }

        if (student.getDateOfBirth() == null ||
                !student.getDateOfBirth().isBefore(java.time.LocalDate.now())) {

            System.out.println("Invalid date of birth!");
            return false;
        }

        if (student.getAdmissionDate() == null ||
                student.getAdmissionDate().isAfter(java.time.LocalDate.now())) {

            System.out.println("Invalid admission date!");
            return false;
        }

        if (student.getDepartmentId() <= 0 ||
                student.getCourseId() <= 0) {

            System.out.println("Invalid department or course ID!");
            return false;
        }

        return true;
    }

    // Add student
    public void addStudent(Student student) {

        if (!validateStudent(student)) {
            System.out.println("Student registration failed!");
            return;
        }

        boolean saved = studentDAO.addStudent(student);

        if (saved) {

            students = studentDAO.getAllStudents();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // View students
    public void viewStudents() {

        System.out.println("\n========== STUDENT DETAILS ==========");

        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search student using ArrayList
    public void searchStudent(String registerNumber) {

        System.out.println("\n========== SEARCH STUDENT ==========");

        boolean found = false;

        for (Student student : students) {

            if (student.getRegisterNumber()
                    .equalsIgnoreCase(registerNumber.trim())) {

                System.out.println(student);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Update student
    public void updateStudent(String registerNumber,
            String newName, String newEmail) {

        System.out.println("\n========== UPDATE STUDENT ==========");

        boolean updated = studentDAO.updateStudent(
                registerNumber, newName, newEmail);

        if (updated) {

            students = studentDAO.getAllStudents();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // Delete student
    public void deleteStudent(String registerNumber) {

        System.out.println("\n========== DELETE STUDENT ==========");

        boolean deleted = studentDAO.deleteStudent(registerNumber);

        if (deleted) {

            students = studentDAO.getAllStudents();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }
}