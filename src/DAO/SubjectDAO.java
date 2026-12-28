package DAO;

import java.sql.*;
import java.util.ArrayList;

import Model.Subject;

public class SubjectDAO {

    // 1. ADD SUBJECT
    public boolean addSubject(Subject subject) {

        String checkSQL = "SELECT * FROM subjects WHERE subject_code = ?";
        String insertSQL = "INSERT INTO subjects "
                + "(subject_code, subject_name, semester, credits, course_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement check = con.prepareStatement(checkSQL)) {

                check.setString(1, subject.getSubjectCode());

                ResultSet rs = check.executeQuery();

                if (rs.next()) {
                    System.out.println("Subject code already exists!");
                    return false;
                }
            }

            try (PreparedStatement ps = con.prepareStatement(insertSQL)) {

                ps.setString(1, subject.getSubjectCode());
                ps.setString(2, subject.getSubjectName());
                ps.setInt(3, subject.getSemester());
                ps.setInt(4, subject.getCredits());
                ps.setInt(5, subject.getCourseId());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Subject added successfully!");
                    return true;
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Invalid course ID or duplicate subject code!");
        } catch (SQLException e) {
            System.out.println("Error adding subject!");
            e.printStackTrace();
        }

        return false;
    }

    // 2. VIEW ALL SUBJECTS
    public ArrayList<Subject> getAllSubjects() {

        ArrayList<Subject> subjects = new ArrayList<>();

        String sql = "SELECT * FROM subjects";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return subjects;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Subject subject = new Subject(
                            rs.getInt("subject_id"),
                            rs.getString("subject_code"),
                            rs.getString("subject_name"),
                            rs.getInt("semester"),
                            rs.getInt("credits"),
                            rs.getInt("course_id"));

                    subjects.add(subject);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving subjects!");
            e.printStackTrace();
        }

        return subjects;
    }

    // 3. SEARCH SUBJECT
    public Subject searchSubject(int subjectId) {

        String sql = "SELECT * FROM subjects WHERE subject_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, subjectId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Subject(
                                rs.getInt("subject_id"),
                                rs.getString("subject_code"),
                                rs.getString("subject_name"),
                                rs.getInt("semester"),
                                rs.getInt("credits"),
                                rs.getInt("course_id"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching subject!");
            e.printStackTrace();
        }

        return null;
    }

    // 4. UPDATE SUBJECT
    public boolean updateSubject(int subjectId, String subjectCode,
            String subjectName, int semester, int credits, int courseId) {

        String checkSQL = "SELECT * FROM subjects "
                + "WHERE subject_code = ? AND subject_id != ?";

        String updateSQL = "UPDATE subjects SET subject_code = ?, "
                + "subject_name = ?, semester = ?, credits = ?, course_id = ? "
                + "WHERE subject_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement check = con.prepareStatement(checkSQL)) {

                check.setString(1, subjectCode);
                check.setInt(2, subjectId);

                ResultSet rs = check.executeQuery();

                if (rs.next()) {
                    System.out.println("Subject code already exists!");
                    return false;
                }
            }

            try (PreparedStatement ps = con.prepareStatement(updateSQL)) {

                ps.setString(1, subjectCode);
                ps.setString(2, subjectName);
                ps.setInt(3, semester);
                ps.setInt(4, credits);
                ps.setInt(5, courseId);
                ps.setInt(6, subjectId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Subject updated successfully!");
                    return true;
                } else {
                    System.out.println("Subject ID not found!");
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Invalid course ID or duplicate subject code!");
        } catch (SQLException e) {
            System.out.println("Error updating subject!");
            e.printStackTrace();
        }

        return false;
    }

    // 5. DELETE SUBJECT
    public boolean deleteSubject(int subjectId) {

        String sql = "DELETE FROM subjects WHERE subject_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, subjectId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Subject deleted successfully!");
                    return true;
                } else {
                    System.out.println("Subject ID not found!");
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(
                    "Cannot delete subject! Attendance or marks records reference it.");
        } catch (SQLException e) {
            System.out.println("Error deleting subject!");
            e.printStackTrace();
        }

        return false;
    }
}