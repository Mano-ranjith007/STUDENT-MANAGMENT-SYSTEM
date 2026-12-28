package Model;

import java.time.LocalDate;

public class Attendance {

    private int attendanceId;
    private int studentId;
    private int subjectId;
    private LocalDate attendanceDate;
    private String status;
    private int facultyId;

    public Attendance(int attendanceId, int studentId,
            int subjectId, LocalDate attendanceDate,
            String status, int facultyId) {

        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.attendanceDate = attendanceDate;
        this.status = status;
        this.facultyId = facultyId;
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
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

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(int facultyId) {
        this.facultyId = facultyId;
    }

    @Override
    public String toString() {

        return "\nAttendance ID: " + attendanceId
                + "\nStudent ID: " + studentId
                + "\nSubject ID: " + subjectId
                + "\nAttendance Date: " + attendanceDate
                + "\nStatus: " + status
                + "\nFaculty ID: " + facultyId
                + "\n";
    }
}