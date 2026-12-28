package Model;

public class Course {

    private int courseId;
    private String courseName;
    private String courseCode;
    private int duration;
    private int departmentId;

    // Constructor
    public Course(int courseId, String courseName,
            String courseCode, int duration, int departmentId) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.duration = duration;
        this.departmentId = departmentId;
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getDuration() {
        return duration;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    // Setters
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    // Display course details
    @Override
    public String toString() {

        return "\nCourse ID: " + courseId
                + "\nCourse Name: " + courseName
                + "\nCourse Code: " + courseCode
                + "\nDuration: " + duration + " years"
                + "\nDepartment ID: " + departmentId
                + "\n";
    }
}