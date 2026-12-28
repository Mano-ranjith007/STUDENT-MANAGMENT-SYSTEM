package Manager;

import java.util.ArrayList;

import Model.Course;
import DAO.CourseDAO;

public class CourseManager {

    private ArrayList<Course> courses = new ArrayList<>();

    private CourseDAO courseDAO = new CourseDAO();

    // Constructor - Load courses from MySQL
    public CourseManager() {

        courses = courseDAO.getAllCourses();

        System.out.println("Total courses loaded into ArrayList: "
                + courses.size());
    }

    // Validate course details
    public boolean validateCourse(Course course) {

        if (course.getCourseName() == null ||
                course.getCourseName().trim().isEmpty()) {

            System.out.println("Course name cannot be empty!");
            return false;
        }

        if (!course.getCourseName().matches("[a-zA-Z. ]+")) {

            System.out.println("Course name must contain only letters!");
            return false;
        }

        if (course.getCourseCode() == null ||
                !course.getCourseCode().matches("[A-Za-z0-9-]+")) {

            System.out.println("Invalid course code!");
            return false;
        }

        if (course.getDuration() <= 0 || course.getDuration() > 6) {

            System.out.println("Course duration must be between 1 and 6 years!");
            return false;
        }

        if (course.getDepartmentId() <= 0) {

            System.out.println("Invalid department ID!");
            return false;
        }

        return true;
    }

    // Add course
    public void addCourse(Course course) {

        if (!validateCourse(course)) {

            System.out.println("Course registration failed!");
            return;
        }

        boolean saved = courseDAO.addCourse(course);

        if (saved) {

            courses = courseDAO.getAllCourses();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // View courses
    public void viewCourses() {

        System.out.println("\n========== COURSE DETAILS ==========");

        if (courses.isEmpty()) {

            System.out.println("No courses available!");
            return;
        }

        for (Course course : courses) {

            System.out.println(course);
        }
    }

    // Search course using ArrayList
    public void searchCourse(int courseId) {

        System.out.println("\n========== SEARCH COURSE ==========");

        boolean found = false;

        for (Course course : courses) {

            if (course.getCourseId() == courseId) {

                System.out.println(course);

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("Course not found!");
        }
    }

    // Update course
    public void updateCourse(int courseId,
            String courseName,
            String courseCode,
            int duration,
            int departmentId) {

        System.out.println("\n========== UPDATE COURSE ==========");

        Course course = new Course(
                courseId,
                courseName,
                courseCode,
                duration,
                departmentId);

        if (!validateCourse(course)) {
            return;
        }

        boolean updated = courseDAO.updateCourse(
                courseId,
                courseName,
                courseCode,
                duration,
                departmentId);

        if (updated) {

            courses = courseDAO.getAllCourses();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // Delete course
    public void deleteCourse(int courseId) {

        System.out.println("\n========== DELETE COURSE ==========");

        boolean deleted = courseDAO.deleteCourse(courseId);

        if (deleted) {

            courses = courseDAO.getAllCourses();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }
}