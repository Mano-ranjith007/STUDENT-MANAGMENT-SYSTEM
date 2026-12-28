package Model;

public class Marks {

    private int markId;
    private int studentId;
    private int subjectId;
    private int examId;
    private double marksObtained;
    private double maxMarks;
    private String grade;

    // Constructor
    public Marks(int markId, int studentId, int subjectId,
                 int examId, double marksObtained,
                 double maxMarks, String grade) {

        this.markId = markId;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.examId = examId;
        this.marksObtained = marksObtained;
        this.maxMarks = maxMarks;
        this.grade = grade;
    }

    // Getters and Setters

    public int getMarkId() {
        return markId;
    }

    public void setMarkId(int markId) {
        this.markId = markId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public int getExamId() {
        return examId;
    }

    public void setExamId(int examId) {
        this.examId = examId;
    }

    public double getMarksObtained() {
        return marksObtained;
    }

    public void setMarksObtained(double marksObtained) {
        this.marksObtained = marksObtained;
    }

    public double getMaxMarks() {
        return maxMarks;
    }

    public void setMaxMarks(double maxMarks) {
        this.maxMarks = maxMarks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    // toString()
    @Override
    public String toString() {
        return "Mark ID: " + markId +
               "\nStudent ID: " + studentId +
               "\nSubject ID: " + subjectId +
               "\nExam ID: " + examId +
               "\nMarks Obtained: " + marksObtained +
               "\nMaximum Marks: " + maxMarks +
               "\nGrade: " + grade;
    }
}