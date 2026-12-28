package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardDAO {

    // Get total record count from a table
    private int getCount(String tableName) {

        String sql = "SELECT COUNT(*) FROM " + tableName;

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return -1;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error fetching " + tableName + " count!");
            e.printStackTrace();
        }

        return -1;
    }

    public int getTotalStudents() {
        return getCount("students");
    }

    public int getTotalDepartments() {
        return getCount("departments");
    }

    public int getTotalCourses() {
        return getCount("courses");
    }

    public int getTotalSubjects() {
        return getCount("subjects");
    }

    public int getTotalFaculty() {
        return getCount("faculty");
    }

    public int getTotalAttendanceRecords() {
        return getCount("attendance");
    }

    public int getTotalExaminations() {
        return getCount("examinations");
    }

    public int getTotalMarksRecords() {
        return getCount("marks");
    }

    public int getTotalFeeRecords() {
        return getCount("fees");
    }
}