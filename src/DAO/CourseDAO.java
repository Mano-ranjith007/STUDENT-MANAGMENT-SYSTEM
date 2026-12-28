package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Model.Course;

public class CourseDAO {

    // Add course
    public boolean addCourse(Course course) {

        String checkQuery = "SELECT course_id FROM courses "
                + "WHERE course_name = ? OR course_code = ?";

        String insertQuery = "INSERT INTO courses "
                + "(course_name, course_code, duration, department_id) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            // Check duplicate course name or code
            try (PreparedStatement check = con.prepareStatement(checkQuery)) {

                check.setString(1, course.getCourseName());
                check.setString(2, course.getCourseCode());

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Course name or code already exists!");
                        return false;
                    }
                }
            }

            // Insert course
            try (PreparedStatement ps = con.prepareStatement(insertQuery)) {

                ps.setString(1, course.getCourseName());
                ps.setString(2, course.getCourseCode());
                ps.setInt(3, course.getDuration());
                ps.setInt(4, course.getDepartmentId());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Course added successfully!");
                    return true;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error adding course!");
            e.printStackTrace();
        }

        return false;
    }

    // Get all courses
    public ArrayList<Course> getAllCourses() {

        ArrayList<Course> courses = new ArrayList<>();

        String query = "SELECT * FROM courses";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return courses;
            }

            try (PreparedStatement ps = con.prepareStatement(query);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Course course = new Course(
                            rs.getInt("course_id"),
                            rs.getString("course_name"),
                            rs.getString("course_code"),
                            rs.getInt("duration"),
                            rs.getInt("department_id"));

                    courses.add(course);
                }
            }

            System.out.println("Courses loaded successfully!");

        } catch (SQLException e) {
            System.out.println("Error loading courses!");
            e.printStackTrace();
        }

        return courses;
    }

    // Search course
    public Course searchCourse(int courseId) {

        String query = "SELECT * FROM courses WHERE course_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, courseId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Course(
                                rs.getInt("course_id"),
                                rs.getString("course_name"),
                                rs.getString("course_code"),
                                rs.getInt("duration"),
                                rs.getInt("department_id"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching course!");
            e.printStackTrace();
        }

        return null;
    }

    // Update course
    public boolean updateCourse(int courseId,
            String courseName,
            String courseCode,
            int duration,
            int departmentId) {

        String checkQuery = "SELECT course_id FROM courses "
                + "WHERE (course_name = ? OR course_code = ?) "
                + "AND course_id <> ?";

        String updateQuery = "UPDATE courses SET course_name = ?, "
                + "course_code = ?, duration = ?, department_id = ? "
                + "WHERE course_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            // Check duplicate name or code
            try (PreparedStatement check = con.prepareStatement(checkQuery)) {

                check.setString(1, courseName);
                check.setString(2, courseCode);
                check.setInt(3, courseId);

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Course name or code already exists!");
                        return false;
                    }
                }
            }

            // Update course
            try (PreparedStatement ps = con.prepareStatement(updateQuery)) {

                ps.setString(1, courseName);
                ps.setString(2, courseCode);
                ps.setInt(3, duration);
                ps.setInt(4, departmentId);
                ps.setInt(5, courseId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Course updated successfully!");
                    return true;
                } else {
                    System.out.println("Course not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error updating course!");
            e.printStackTrace();
        }

        return false;
    }

    // Delete course
    public boolean deleteCourse(int courseId) {

        String query = "DELETE FROM courses WHERE course_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, courseId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Course deleted successfully!");
                    return true;
                } else {
                    System.out.println("Course not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Cannot delete course! "
                    + "It may be referenced by students, subjects or examinations.");
        }

        return false;
    }
}