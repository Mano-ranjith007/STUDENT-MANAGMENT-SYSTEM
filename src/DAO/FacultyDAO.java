package DAO;

import java.sql.*;
import java.util.ArrayList;

import Model.Faculty;

public class FacultyDAO {

    // 1. ADD FACULTY
    public boolean addFaculty(Faculty faculty) {

        String checkSQL = "SELECT * FROM faculty "
                + "WHERE employee_id = ? OR email = ?";

        String insertSQL = "INSERT INTO faculty "
                + "(employee_id, faculty_name, email, phone, "
                + "designation, department_id) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement check = con.prepareStatement(checkSQL)) {

                check.setString(1, faculty.getEmployeeId());
                check.setString(2, faculty.getEmail());

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        System.out.println(
                                "Employee ID or Email already exists!");
                        return false;
                    }
                }
            }

            try (PreparedStatement ps = con.prepareStatement(insertSQL)) {

                ps.setString(1, faculty.getEmployeeId());
                ps.setString(2, faculty.getFacultyName());
                ps.setString(3, faculty.getEmail());
                ps.setString(4, faculty.getPhone());
                ps.setString(5, faculty.getDesignation());
                ps.setInt(6, faculty.getDepartmentId());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Faculty added successfully!");
                    return true;
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(
                    "Duplicate employee ID/email or invalid department ID!");
        } catch (SQLException e) {
            System.out.println("Error adding faculty!");
            e.printStackTrace();
        }

        return false;
    }

    // 2. VIEW ALL FACULTY
    public ArrayList<Faculty> getAllFaculty() {

        ArrayList<Faculty> facultyList = new ArrayList<>();

        String sql = "SELECT * FROM faculty";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return facultyList;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Faculty faculty = new Faculty(
                            rs.getInt("faculty_id"),
                            rs.getString("employee_id"),
                            rs.getString("faculty_name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("designation"),
                            rs.getInt("department_id"));

                    facultyList.add(faculty);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving faculty!");
            e.printStackTrace();
        }

        return facultyList;
    }

    // 3. SEARCH FACULTY
    public Faculty searchFaculty(int facultyId) {

        String sql = "SELECT * FROM faculty WHERE faculty_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, facultyId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Faculty(
                                rs.getInt("faculty_id"),
                                rs.getString("employee_id"),
                                rs.getString("faculty_name"),
                                rs.getString("email"),
                                rs.getString("phone"),
                                rs.getString("designation"),
                                rs.getInt("department_id"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching faculty!");
            e.printStackTrace();
        }

        return null;
    }

    // 4. UPDATE FACULTY
    public boolean updateFaculty(int facultyId, String employeeId,
            String facultyName, String email, String phone,
            String designation, int departmentId) {

        String checkSQL = "SELECT * FROM faculty "
                + "WHERE (employee_id = ? OR email = ?) "
                + "AND faculty_id != ?";

        String updateSQL = "UPDATE faculty SET employee_id = ?, "
                + "faculty_name = ?, email = ?, phone = ?, "
                + "designation = ?, department_id = ? "
                + "WHERE faculty_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement check = con.prepareStatement(checkSQL)) {

                check.setString(1, employeeId);
                check.setString(2, email);
                check.setInt(3, facultyId);

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        System.out.println(
                                "Employee ID or Email already exists!");
                        return false;
                    }
                }
            }

            try (PreparedStatement ps = con.prepareStatement(updateSQL)) {

                ps.setString(1, employeeId);
                ps.setString(2, facultyName);
                ps.setString(3, email);
                ps.setString(4, phone);
                ps.setString(5, designation);
                ps.setInt(6, departmentId);
                ps.setInt(7, facultyId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Faculty updated successfully!");
                    return true;
                } else {
                    System.out.println("Faculty ID not found!");
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(
                    "Duplicate employee ID/email or invalid department ID!");
        } catch (SQLException e) {
            System.out.println("Error updating faculty!");
            e.printStackTrace();
        }

        return false;
    }

    // 5. DELETE FACULTY
    public boolean deleteFaculty(int facultyId) {

        String sql = "DELETE FROM faculty WHERE faculty_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, facultyId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Faculty deleted successfully!");
                    return true;
                } else {
                    System.out.println("Faculty ID not found!");
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(
                    "Cannot delete faculty! Attendance records reference this faculty.");
        } catch (SQLException e) {
            System.out.println("Error deleting faculty!");
            e.printStackTrace();
        }

        return false;
    }
}