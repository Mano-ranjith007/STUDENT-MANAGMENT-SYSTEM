package Model;

public class Subject {

    private int subjectId;
    private String subjectCode;
    private String subjectName;
    private int semester;
    private int credits;
    private int courseId;

    public Subject(int subjectId, String subjectCode,
            String subjectName, int semester,
            int credits, int courseId) {

        this.subjectId = subjectId;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.semester = semester;
        this.credits = credits;
        this.courseId = courseId;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    @Override
    public String toString() {

        return "\nSubject ID: " + subjectId
                + "\nSubject Code: " + subjectCode
                + "\nSubject Name: " + subjectName
                + "\nSemester: " + semester
                + "\nCredits: " + credits
                + "\nCourse ID: " + courseId
                + "\n";
    }
}