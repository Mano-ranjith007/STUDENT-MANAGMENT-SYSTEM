package Manager;

import DAO.DashboardDAO;

public class DashboardManager {

    private DashboardDAO dashboardDAO;

    public DashboardManager() {
        dashboardDAO = new DashboardDAO();
    }

    public void displayDashboard() {

        System.out.println("\n==========================================");
        System.out.println("       STUDENT MANAGEMENT DASHBOARD");
        System.out.println("==========================================");

        System.out.println("\n--------- ACADEMIC OVERVIEW ---------");

        System.out.println("Total Students       : "
                + dashboardDAO.getTotalStudents());

        System.out.println("Total Departments    : "
                + dashboardDAO.getTotalDepartments());

        System.out.println("Total Courses        : "
                + dashboardDAO.getTotalCourses());

        System.out.println("Total Subjects       : "
                + dashboardDAO.getTotalSubjects());

        System.out.println("Total Faculty        : "
                + dashboardDAO.getTotalFaculty());

        System.out.println("\n--------- EXAMINATION OVERVIEW ---------");

        System.out.println("Total Examinations   : "
                + dashboardDAO.getTotalExaminations());

        System.out.println("Total Marks Records  : "
                + dashboardDAO.getTotalMarksRecords());

        System.out.println("\n--------- STUDENT ACTIVITY ---------");

        System.out.println("Attendance Records   : "
                + dashboardDAO.getTotalAttendanceRecords());

        System.out.println("Fee Records          : "
                + dashboardDAO.getTotalFeeRecords());

        System.out.println("\n==========================================");
    }
}