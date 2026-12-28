package DAO;

import Model.Marks;

import java.sql.*;
import java.util.ArrayList;

public class MarksDAO {

    // 1. Add Marks
    public boolean addMarks(Marks marks) {

        String sql = "INSERT INTO marks " +
                "(student_id, subject_id, exam_id, marks_obtained, max_marks, grade) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, marks.getStudentId());
                ps.setInt(2, marks.getSubjectId());
                ps.setInt(3, marks.getExamId());
                ps.setDouble(4, marks.getMarksObtained());
                ps.setDouble(5, marks.getMaxMarks());
                ps.setString(6, marks.getGrade());

                ps.executeUpdate();

                System.out.println("Marks added successfully!");
                return true;
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Duplicate marks record or invalid Student, Subject or Exam ID!");
        } catch (SQLException e) {
            System.out.println("Error adding marks!");
            e.printStackTrace();
        }

        return false;
    }

    // 2. View All Marks
    public ArrayList<Marks> getAllMarks() {

        ArrayList<Marks> marksList = new ArrayList<>();

        String sql = "SELECT * FROM marks";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return marksList;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Marks marks = new Marks(
                            rs.getInt("mark_id"),
                            rs.getInt("student_id"),
                            rs.getInt("subject_id"),
                            rs.getInt("exam_id"),
                            rs.getDouble("marks_obtained"),
                            rs.getDouble("max_marks"),
                            rs.getString("grade")
                    );

                    marksList.add(marks);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving marks!");
            e.printStackTrace();
        }

        return marksList;
    }

    // 3. Search Marks
    public Marks searchMarks(int markId) {

        String sql = "SELECT * FROM marks WHERE mark_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, markId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Marks(
                                rs.getInt("mark_id"),
                                rs.getInt("student_id"),
                                rs.getInt("subject_id"),
                                rs.getInt("exam_id"),
                                rs.getDouble("marks_obtained"),
                                rs.getDouble("max_marks"),
                                rs.getString("grade")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching marks!");
            e.printStackTrace();
        }

        return null;
    }

    // 4. Update Marks
    public boolean updateMarks(int markId, int studentId, int subjectId,
                               int examId, double marksObtained,
                               double maxMarks, String grade) {

        String sql = "UPDATE marks SET student_id = ?, subject_id = ?, " +
                "exam_id = ?, marks_obtained = ?, max_marks = ?, grade = ? " +
                "WHERE mark_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, studentId);
                ps.setInt(2, subjectId);
                ps.setInt(3, examId);
                ps.setDouble(4, marksObtained);
                ps.setDouble(5, maxMarks);
                ps.setString(6, grade);
                ps.setInt(7, markId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Marks updated successfully!");
                    return true;
                } else {
                    System.out.println("Marks ID not found!");
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Duplicate marks record or invalid Student, Subject or Exam ID!");
        } catch (SQLException e) {
            System.out.println("Error updating marks!");
            e.printStackTrace();
        }

        return false;
    }

    // 5. Delete Marks
    public boolean deleteMarks(int markId) {

        String sql = "DELETE FROM marks WHERE mark_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, markId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Marks deleted successfully!");
                    return true;
                } else {
                    System.out.println("Marks ID not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error deleting marks!");
            e.printStackTrace();
        }

        return false;
    }
}