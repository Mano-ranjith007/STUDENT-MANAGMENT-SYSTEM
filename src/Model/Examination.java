package Model;

import java.time.LocalDate;

public class Examination {

    private int examId;
    private String examName;
    private String examType;
    private int semester;
    private String academicYear;
    private LocalDate examDate;
    private int courseId;

    // Constructor
    public Examination(int examId, String examName, String examType,
            int semester, String academicYear,
            LocalDate examDate, int courseId) {

        this.examId = examId;
        this.examName = examName;
        this.examType = examType;
        this.semester = semester;
        this.academicYear = academicYear;
        this.examDate = examDate;
        this.courseId = courseId;
    }

    // Getters and Setters

    public int getExamId() {
        return examId;
    }

    public void setExamId(int examId) {
        this.examId = examId;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    public String getExamType() {
        return examType;
    }

    public void setExamType(String examType) {
        this.examType = examType;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    // toString()
    @Override
    public String toString() {
        return "Exam ID: " + examId +
                "\nExam Name: " + examName +
                "\nExam Type: " + examType +
                "\nSemester: " + semester +
                "\nAcademic Year: " + academicYear +
                "\nExam Date: " + examDate +
                "\nCourse ID: " + courseId +
                "\n-----------------------------";
    }
}