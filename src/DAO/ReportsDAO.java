package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ReportsDAO {

    // 1. STUDENT DETAILS REPORT

    public ArrayList<String[]> getStudentDetailsReport() {

        ArrayList<String[]> reportList = new ArrayList<>();

        String sql = "SELECT s.student_id, s.register_number, " +
                "s.student_name, d.department_name, c.course_name " +
                "FROM students s " +
                "INNER JOIN departments d ON s.department_id = d.department_id " +
                "INNER JOIN courses c ON s.course_id = c.course_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return reportList;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String[] student = {
                        String.valueOf(rs.getInt("student_id")),
                        rs.getString("register_number"),
                        rs.getString("student_name"),
                        rs.getString("department_name"),
                        rs.getString("course_name")
                    };

                    reportList.add(student);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error generating student report!");
            e.printStackTrace();
        }

        return reportList;
    }


    // 2. STUDENT MARKS AND GRADES REPORT

    public ArrayList<String[]> getStudentMarksReport() {

        ArrayList<String[]> reportList = new ArrayList<>();

        String sql = "SELECT s.register_number, s.student_name, " +
                "sub.subject_name, e.exam_name, " +
                "m.marks_obtained, m.max_marks, m.grade " +
                "FROM marks m " +
                "INNER JOIN students s ON m.student_id = s.student_id " +
                "INNER JOIN subjects sub ON m.subject_id = sub.subject_id " +
                "INNER JOIN examinations e ON m.exam_id = e.exam_id " +
                "ORDER BY s.student_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return reportList;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String[] marks = {
                        rs.getString("register_number"),
                        rs.getString("student_name"),
                        rs.getString("subject_name"),
                        rs.getString("exam_name"),
                        String.valueOf(rs.getDouble("marks_obtained")),
                        String.valueOf(rs.getDouble("max_marks")),
                        rs.getString("grade")
                    };

                    reportList.add(marks);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error generating marks report!");
            e.printStackTrace();
        }

        return reportList;
    }


    // 3. STUDENT ATTENDANCE REPORT

    public ArrayList<String[]> getAttendanceReport() {

        ArrayList<String[]> reportList = new ArrayList<>();

        String sql = "SELECT s.register_number, s.student_name, " +
                "SUM(CASE WHEN a.status = 'PRESENT' THEN 1 ELSE 0 END) AS present_days, " +
                "SUM(CASE WHEN a.status = 'ABSENT' THEN 1 ELSE 0 END) AS absent_days, " +
                "COUNT(a.attendance_id) AS total_days, " +
                "CASE WHEN COUNT(a.attendance_id) = 0 THEN 0 " +
                "ELSE ROUND(SUM(CASE WHEN a.status = 'PRESENT' THEN 1 ELSE 0 END) " +
                "* 100.0 / COUNT(a.attendance_id), 2) END AS percentage " +
                "FROM students s " +
                "LEFT JOIN attendance a ON s.student_id = a.student_id " +
                "GROUP BY s.student_id, s.register_number, s.student_name " +
                "ORDER BY s.student_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return reportList;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String[] attendance = {
                        rs.getString("register_number"),
                        rs.getString("student_name"),
                        String.valueOf(rs.getInt("present_days")),
                        String.valueOf(rs.getInt("absent_days")),
                        String.valueOf(rs.getInt("total_days")),
                        String.valueOf(rs.getDouble("percentage"))
                    };

                    reportList.add(attendance);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error generating attendance report!");
            e.printStackTrace();
        }

        return reportList;
    }


    // 4. FEE PAYMENT AND PENDING BALANCE REPORT

    public ArrayList<String[]> getFeePaymentReport() {

        ArrayList<String[]> reportList = new ArrayList<>();

        String sql = "SELECT s.register_number, s.student_name, " +
                "f.fee_type, f.total_amount, f.paid_amount, " +
                "(f.total_amount - f.paid_amount) AS pending_amount, " +
                "f.payment_status " +
                "FROM fees f " +
                "INNER JOIN students s ON f.student_id = s.student_id " +
                "ORDER BY s.student_id, f.fee_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return reportList;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String[] fee = {
                        rs.getString("register_number"),
                        rs.getString("student_name"),
                        rs.getString("fee_type"),
                        String.valueOf(rs.getDouble("total_amount")),
                        String.valueOf(rs.getDouble("paid_amount")),
                        String.valueOf(rs.getDouble("pending_amount")),
                        rs.getString("payment_status")
                    };

                    reportList.add(fee);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error generating fee report!");
            e.printStackTrace();
        }

        return reportList;
    }
}