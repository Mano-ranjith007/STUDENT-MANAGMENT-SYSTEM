package Manager;

import java.util.ArrayList;
import java.time.LocalDate;
import java.sql.Date;

import Model.Attendance;
import DAO.AttendanceDAO;

public class AttendanceManager {

    private ArrayList<Attendance> attendanceList = new ArrayList<>();
    private AttendanceDAO attendanceDAO = new AttendanceDAO();

    public AttendanceManager() {
        attendanceList = attendanceDAO.getAllAttendance();

        System.out.println(
                "Total attendance records loaded into ArrayList: "
                        + attendanceList.size());
    }

    // Validate attendance details
    public boolean validateAttendance(Attendance attendance) {

        if (attendance.getStudentId() <= 0) {
            System.out.println("Invalid student ID!");
            return false;
        }

        if (attendance.getSubjectId() <= 0) {
            System.out.println("Invalid subject ID!");
            return false;
        }

        if (attendance.getFacultyId() <= 0) {
            System.out.println("Invalid faculty ID!");
            return false;
        }

        if (attendance.getAttendanceDate() == null ||
                attendance.getAttendanceDate().isAfter(LocalDate.now())) {
            System.out.println("Invalid attendance date!");
            return false;
        }

        if (attendance.getStatus() == null ||
                !(attendance.getStatus().equalsIgnoreCase("PRESENT") ||
                        attendance.getStatus().equalsIgnoreCase("ABSENT"))) {

            System.out.println("Status must be PRESENT or ABSENT!");
            return false;
        }

        attendance.setStatus(attendance.getStatus().toUpperCase());

        return true;
    }

    // Add attendance
    public void addAttendance(Attendance attendance) {

        System.out.println("\n========== ADD ATTENDANCE ==========");

        if (!validateAttendance(attendance)) {
            System.out.println("Attendance registration failed!");
            return;
        }

        boolean saved = attendanceDAO.addAttendance(attendance);

        if (saved) {
            attendanceList = attendanceDAO.getAllAttendance();
            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // View all attendance
    public void viewAttendance() {

        System.out.println("\n========== ATTENDANCE DETAILS ==========");

        if (attendanceList.isEmpty()) {
            System.out.println("No attendance records available!");
            return;
        }

        for (Attendance attendance : attendanceList) {
            System.out.println(attendance);
        }
    }

    // Search attendance by ID
    public void searchAttendance(int attendanceId) {

        System.out.println("\n========== SEARCH ATTENDANCE ==========");

        boolean found = false;

        for (Attendance attendance : attendanceList) {

            if (attendance.getAttendanceId() == attendanceId) {
                System.out.println(attendance);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Attendance record not found!");
        }
    }

    // Update attendance
    public void updateAttendance(
            int attendanceId,
            int studentId,
            int subjectId,
            LocalDate attendanceDate,
            String status,
            int facultyId) {

        System.out.println("\n========== UPDATE ATTENDANCE ==========");

        Attendance attendance = new Attendance(
                attendanceId,
                studentId,
                subjectId,
                attendanceDate,
                status,
                facultyId
        );

        if (!validateAttendance(attendance)) {
            System.out.println("Attendance update failed!");
            return;
        }

        boolean updated = attendanceDAO.updateAttendance(
                attendanceId,
                studentId,
                subjectId,
                Date.valueOf(attendanceDate),
                attendance.getStatus(),
                facultyId
        );

        if (updated) {
            attendanceList = attendanceDAO.getAllAttendance();
            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // Delete attendance
    public void deleteAttendance(int attendanceId) {

        System.out.println("\n========== DELETE ATTENDANCE ==========");

        boolean deleted = attendanceDAO.deleteAttendance(attendanceId);

        if (deleted) {
            attendanceList = attendanceDAO.getAllAttendance();
            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // Calculate attendance percentage
    public void viewAttendancePercentage(int studentId, int subjectId) {

        System.out.println("\n========== ATTENDANCE PERCENTAGE ==========");

        double percentage = attendanceDAO.calculateAttendancePercentage(
                studentId, subjectId);

        if (percentage == -1) {
            System.out.println("Unable to calculate attendance percentage!");
        } else if (percentage == 0) {
            System.out.println("No attendance records found!");
        } else {
            System.out.printf("Attendance Percentage: %.2f%%%n", percentage);
        }
    }
}