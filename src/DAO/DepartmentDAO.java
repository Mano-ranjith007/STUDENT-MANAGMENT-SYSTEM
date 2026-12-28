package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Model.Department;

public class DepartmentDAO {

    // Add department
    public boolean addDepartment(Department department) {

        String query = "INSERT INTO departments "
                + "(department_name, department_code, hod_name) "
                + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            String checkQuery = "SELECT department_id FROM departments "
                    + "WHERE department_name = ? OR department_code = ?";

            try (PreparedStatement check = con.prepareStatement(checkQuery)) {

                check.setString(1, department.getDepartmentName());
                check.setString(2, department.getDepartmentCode());

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Department name or code already exists!");
                        return false;
                    }
                }
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setString(1, department.getDepartmentName());
                ps.setString(2, department.getDepartmentCode());
                ps.setString(3, department.getHodName());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Department added successfully!");
                    return true;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error adding department!");
            e.printStackTrace();
        }

        return false;
    }

    // Get all departments
    public ArrayList<Department> getAllDepartments() {

        ArrayList<Department> departments = new ArrayList<>();

        String query = "SELECT * FROM departments";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return departments;
            }

            try (PreparedStatement ps = con.prepareStatement(query);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Department department = new Department(
                            rs.getInt("department_id"),
                            rs.getString("department_name"),
                            rs.getString("department_code"),
                            rs.getString("hod_name"));

                    departments.add(department);
                }
            }

            System.out.println("Departments loaded successfully!");

        } catch (SQLException e) {
            System.out.println("Error loading departments!");
            e.printStackTrace();
        }

        return departments;
    }

    // Search department
    public Department searchDepartment(int departmentId) {

        String query = "SELECT * FROM departments WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, departmentId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Department(
                                rs.getInt("department_id"),
                                rs.getString("department_name"),
                                rs.getString("department_code"),
                                rs.getString("hod_name"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching department!");
            e.printStackTrace();
        }

        return null;
    }

    // Update department
    public boolean updateDepartment(int departmentId,
            String departmentName, String departmentCode, String hodName) {

        String query = "UPDATE departments SET department_name = ?, "
                + "department_code = ?, hod_name = ? "
                + "WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setString(1, departmentName);
                ps.setString(2, departmentCode);
                ps.setString(3, hodName);
                ps.setInt(4, departmentId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Department updated successfully!");
                    return true;
                } else {
                    System.out.println("Department not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error updating department!");
            e.printStackTrace();
        }

        return false;
    }

    // Delete department
    public boolean deleteDepartment(int departmentId) {

        String query = "DELETE FROM departments WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, departmentId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Department deleted successfully!");
                    return true;
                } else {
                    System.out.println("Department not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Cannot delete department! "
                    + "It may be referenced by courses or students.");
        }

        return false;
    }
}