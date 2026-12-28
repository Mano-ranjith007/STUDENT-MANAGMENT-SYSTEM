package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;

import Model.Examination;

public class ExaminationDAO {

    // 1. Add Examination
    public boolean addExamination(Examination examination) {

        String sql = "INSERT INTO examinations "
                + "(exam_name, exam_type, semester, academic_year, exam_date, course_id) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (con == null) {
                return false;
            }

            ps.setString(1, examination.getExamName());
            ps.setString(2, examination.getExamType());
            ps.setInt(3, examination.getSemester());
            ps.setString(4, examination.getAcademicYear());
            ps.setDate(5, Date.valueOf(examination.getExamDate()));
            ps.setInt(6, examination.getCourseId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Examination added successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error adding examination!");
            e.printStackTrace();
        }

        return false;
    }

    // 2. View All Examinations
    public ArrayList<Examination> getAllExaminations() {

        ArrayList<Examination> examinations = new ArrayList<>();

        String sql = "SELECT * FROM examinations ORDER BY exam_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return examinations;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Examination examination = new Examination(
                            rs.getInt("exam_id"),
                            rs.getString("exam_name"),
                            rs.getString("exam_type"),
                            rs.getInt("semester"),
                            rs.getString("academic_year"),
                            rs.getDate("exam_date").toLocalDate(),
                            rs.getInt("course_id")
                    );

                    examinations.add(examination);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving examinations!");
            e.printStackTrace();
        }

        return examinations;
    }

    // 3. Search Examination
    public Examination searchExamination(int examId) {

        String sql = "SELECT * FROM examinations WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, examId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Examination(
                                rs.getInt("exam_id"),
                                rs.getString("exam_name"),
                                rs.getString("exam_type"),
                                rs.getInt("semester"),
                                rs.getString("academic_year"),
                                rs.getDate("exam_date").toLocalDate(),
                                rs.getInt("course_id")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching examination!");
            e.printStackTrace();
        }

        return null;
    }

    // 4. Update Examination
    public boolean updateExamination(int examId, String examName,
            String examType, int semester, String academicYear,
            Date examDate, int courseId) {

        String sql = "UPDATE examinations SET exam_name=?, exam_type=?, "
                + "semester=?, academic_year=?, exam_date=?, course_id=? "
                + "WHERE exam_id=?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, examName);
                ps.setString(2, examType);
                ps.setInt(3, semester);
                ps.setString(4, academicYear);
                ps.setDate(5, examDate);
                ps.setInt(6, courseId);
                ps.setInt(7, examId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Examination updated successfully!");
                    return true;
                } else {
                    System.out.println("Examination not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error updating examination!");
            e.printStackTrace();
        }

        return false;
    }

    // 5. Delete Examination
    public boolean deleteExamination(int examId) {

        String sql = "DELETE FROM examinations WHERE exam_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, examId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Examination deleted successfully!");
                    return true;
                } else {
                    System.out.println("Examination not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Cannot delete examination because marks may be associated with it!");
            e.printStackTrace();
        }

        return false;
    }
}