package DAO;

import java.sql.*;
import java.util.ArrayList;

import Model.Attendance;

public class AttendanceDAO {

    // 1. MARK ATTENDANCE
    public boolean addAttendance(Attendance attendance) {

        String sql = "INSERT INTO attendance "
                + "(student_id, subject_id, attendance_date, status, faculty_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, attendance.getStudentId());
                ps.setInt(2, attendance.getSubjectId());
                ps.setDate(3, Date.valueOf(attendance.getAttendanceDate()));
                ps.setString(4, attendance.getStatus());
                ps.setInt(5, attendance.getFacultyId());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Attendance marked successfully!");
                    return true;
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(
                    "Duplicate attendance or invalid Student, Subject or Faculty ID!");
        } catch (SQLException e) {
            System.out.println("Error marking attendance!");
            e.printStackTrace();
        }

        return false;
    }

    // 2. VIEW ALL ATTENDANCE
    public ArrayList<Attendance> getAllAttendance() {

        ArrayList<Attendance> attendanceList = new ArrayList<>();

        String sql = "SELECT * FROM attendance ORDER BY attendance_date DESC";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return attendanceList;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Attendance attendance = new Attendance(
                            rs.getInt("attendance_id"),
                            rs.getInt("student_id"),
                            rs.getInt("subject_id"),
                            rs.getDate("attendance_date").toLocalDate(),
                            rs.getString("status"),
                            rs.getInt("faculty_id"));

                    attendanceList.add(attendance);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving attendance!");
            e.printStackTrace();
        }

        return attendanceList;
    }

    // 3. SEARCH ATTENDANCE BY ID
    public Attendance searchAttendance(int attendanceId) {

        String sql = "SELECT * FROM attendance WHERE attendance_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, attendanceId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Attendance(
                                rs.getInt("attendance_id"),
                                rs.getInt("student_id"),
                                rs.getInt("subject_id"),
                                rs.getDate("attendance_date").toLocalDate(),
                                rs.getString("status"),
                                rs.getInt("faculty_id"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching attendance!");
            e.printStackTrace();
        }

        return null;
    }

    // 4. UPDATE ATTENDANCE
    public boolean updateAttendance(
            int attendanceId,
            int studentId,
            int subjectId,
            Date attendanceDate,
            String status,
            int facultyId) {

        String sql = "UPDATE attendance SET student_id = ?, "
                + "subject_id = ?, attendance_date = ?, "
                + "status = ?, faculty_id = ? "
                + "WHERE attendance_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, studentId);
                ps.setInt(2, subjectId);
                ps.setDate(3, attendanceDate);
                ps.setString(4, status);
                ps.setInt(5, facultyId);
                ps.setInt(6, attendanceId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Attendance updated successfully!");
                    return true;
                } else {
                    System.out.println("Attendance ID not found!");
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(
                    "Duplicate attendance or invalid related ID!");
        } catch (SQLException e) {
            System.out.println("Error updating attendance!");
            e.printStackTrace();
        }

        return false;
    }

    // 5. DELETE ATTENDANCE
    public boolean deleteAttendance(int attendanceId) {

        String sql = "DELETE FROM attendance WHERE attendance_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, attendanceId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Attendance deleted successfully!");
                    return true;
                } else {
                    System.out.println("Attendance ID not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error deleting attendance!");
            e.printStackTrace();
        }

        return false;
    }

    // 6. CALCULATE ATTENDANCE PERCENTAGE
    public double calculateAttendancePercentage(
            int studentId, int subjectId) {

        String sql = "SELECT "
                + "COUNT(*) AS total, "
                + "SUM(CASE WHEN status = 'PRESENT' THEN 1 ELSE 0 END) AS present "
                + "FROM attendance "
                + "WHERE student_id = ? AND subject_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return -1;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, studentId);
                ps.setInt(2, subjectId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        int total = rs.getInt("total");
                        int present = rs.getInt("present");

                        if (total == 0) {
                            System.out.println("No attendance records found!");
                            return 0;
                        }

                        return (present * 100.0) / total;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error calculating attendance percentage!");
            e.printStackTrace();
        }

        return -1;
    }
}