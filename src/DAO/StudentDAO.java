package DAO;

import Model.Student;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class StudentDAO {

    // Add student
    public boolean addStudent(Student student) {

        String checkQuery = "SELECT register_number, email FROM students "
                + "WHERE register_number = ? OR email = ?";

        String insertQuery = "INSERT INTO students "
                + "(register_number, student_name, email, phone, gender, "
                + "date_of_birth, address, admission_date, department_id, course_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            // Check duplicate register number or email
            try (PreparedStatement check = con.prepareStatement(checkQuery)) {

                check.setString(1, student.getRegisterNumber());
                check.setString(2, student.getEmail());

                try (ResultSet rs = check.executeQuery()) {

                    while (rs.next()) {

                        if (rs.getString("register_number")
                                .equalsIgnoreCase(student.getRegisterNumber())) {

                            System.out.println("Register number already exists!");
                            return false;
                        }

                        if (rs.getString("email")
                                .equalsIgnoreCase(student.getEmail())) {

                            System.out.println("Email already exists!");
                            return false;
                        }
                    }
                }
            }

            // Insert student
            try (PreparedStatement ps = con.prepareStatement(insertQuery)) {

                ps.setString(1, student.getRegisterNumber());
                ps.setString(2, student.getStudentName());
                ps.setString(3, student.getEmail());
                ps.setString(4, student.getPhone());
                ps.setString(5, student.getGender());

                ps.setDate(6, student.getDateOfBirth() == null
                        ? null : Date.valueOf(student.getDateOfBirth()));

                ps.setString(7, student.getAddress());

                ps.setDate(8, student.getAdmissionDate() == null
                        ? null : Date.valueOf(student.getAdmissionDate()));

                ps.setInt(9, student.getDepartmentId());
                ps.setInt(10, student.getCourseId());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student added successfully!");
                    return true;
                }
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("Duplicate register number or email!");
            } else {
                System.out.println("Error adding student!");
                e.printStackTrace();
            }
        }

        return false;
    }

    // Get all students
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return list;
            }

            try (PreparedStatement ps = con.prepareStatement(query);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Student student = new Student(
                            rs.getInt("student_id"),
                            rs.getString("register_number"),
                            rs.getString("student_name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("gender"),
                            rs.getDate("date_of_birth") == null ? null
                                    : rs.getDate("date_of_birth").toLocalDate(),
                            rs.getString("address"),
                            rs.getDate("admission_date") == null ? null
                                    : rs.getDate("admission_date").toLocalDate(),
                            rs.getInt("department_id"),
                            rs.getInt("course_id"));

                    list.add(student);
                }
            }

            System.out.println("Students loaded from MySQL successfully!");

        } catch (SQLException e) {
            System.out.println("Error loading students!");
            e.printStackTrace();
        }

        return list;
    }

    // View students directly from database
    public void viewStudents() {

        ArrayList<Student> list = getAllStudents();

        for (Student student : list) {
            System.out.println(student);
        }
    }

    // Search student directly from database
    public void searchStudent(String registerNumber) {

        String query = "SELECT * FROM students WHERE register_number = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setString(1, registerNumber);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Student found!");
                        System.out.println("Name: " + rs.getString("student_name"));
                        System.out.println("Email: " + rs.getString("email"));
                    } else {
                        System.out.println("Student not found!");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching student!");
            e.printStackTrace();
        }
    }

    // Update student
    public boolean updateStudent(String registerNumber,
            String newName, String newEmail) {

        String checkQuery = "SELECT register_number FROM students "
                + "WHERE email = ? AND register_number <> ?";

        String updateQuery = "UPDATE students SET student_name = ?, email = ? "
                + "WHERE register_number = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            // Check whether email belongs to another student
            try (PreparedStatement check = con.prepareStatement(checkQuery)) {

                check.setString(1, newEmail);
                check.setString(2, registerNumber);

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Email already belongs to another student!");
                        return false;
                    }
                }
            }

            // Update student details
            try (PreparedStatement ps = con.prepareStatement(updateQuery)) {

                ps.setString(1, newName);
                ps.setString(2, newEmail);
                ps.setString(3, registerNumber);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student updated successfully!");
                    return true;
                } else {
                    System.out.println("Student not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error updating student!");
            e.printStackTrace();
        }

        return false;
    }

    // Delete student
    public boolean deleteStudent(String registerNumber) {

        String query = "DELETE FROM students WHERE register_number = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setString(1, registerNumber);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student deleted successfully!");
                    return true;
                } else {
                    System.out.println("Student not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error deleting student!");
            System.out.println("The student may have related attendance, marks or fee records.");
            e.printStackTrace();
        }

        return false;
    }
}