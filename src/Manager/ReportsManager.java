package Manager;

import DAO.ReportsDAO;
import java.util.ArrayList;

public class ReportsManager {

    private ReportsDAO reportsDAO = new ReportsDAO();

    // Helper method to format table columns
    private String format(String text, int width) {

        if (text == null) {
            text = "";
        }

        if (text.length() > width) {
            text = text.substring(0, width - 3) + "...";
        }

        return String.format("%-" + width + "s", text);
    }

    // Helper method to shorten examination names
    private String formatExam(String examName) {

        if (examName == null) {
            return "";
        }

        return examName.replace("Internal Assessment", "IA");
    }


    // 1. STUDENT DETAILS REPORT

    public void displayStudentDetailsReport() {

        ArrayList<String[]> students =
                reportsDAO.getStudentDetailsReport();

        System.out.println("\n================ STUDENT DETAILS REPORT ================\n");

        System.out.printf("%-8s %-18s %-22s %-20s %-15s%n",
                "ID", "Register No", "Student Name",
                "Department", "Course");

        System.out.println(
                "------------------------------------------------------------------------------------------");

        for (String[] s : students) {

            System.out.printf("%-8s %-18s %-22s %-20s %-15s%n",
                    s[0],
                    s[1],
                    format(s[2], 22),
                    format(s[3], 20),
                    format(s[4], 15));
        }

        System.out.println(
                "\nTotal Students: " + students.size());
    }


    // 2. STUDENT MARKS AND GRADES REPORT

    public void displayStudentMarksReport() {

        ArrayList<String[]> marks =
                reportsDAO.getStudentMarksReport();

        System.out.println("\n================ STUDENT MARKS REPORT ================\n");

        System.out.printf("%-18s %-20s %-18s %-18s %-12s %-12s %-8s%n",
                "Register No", "Student Name", "Subject",
                "Examination", "Marks", "Max Marks", "Grade");

        System.out.println(
                "---------------------------------------------------------------------------------------------------------");

        for (String[] m : marks) {

            System.out.printf("%-18s %-20s %-18s %-18s %-12s %-12s %-8s%n",
                    m[0],
                    format(m[1], 20),
                    format(m[2], 18),
                    format(formatExam(m[3]), 18),
                    m[4],
                    m[5],
                    m[6]);
        }

        System.out.println("\nTotal Mark Records: " + marks.size());
    }


    // 3. STUDENT ATTENDANCE REPORT

    public void displayAttendanceReport() {

        ArrayList<String[]> attendance =
                reportsDAO.getAttendanceReport();

        System.out.println("\n================ STUDENT ATTENDANCE REPORT ================\n");

        System.out.printf("%-18s %-22s %-12s %-12s %-12s %-12s%n",
                "Register No", "Student Name", "Present",
                "Absent", "Total", "Percentage");

        System.out.println(
                "--------------------------------------------------------------------------------");

        for (String[] a : attendance) {

            System.out.printf("%-18s %-22s %-12s %-12s %-12s %-12s%n",
                    a[0],
                    format(a[1], 22),
                    a[2],
                    a[3],
                    a[4],
                    a[5] + "%");
        }

        System.out.println("\nTotal Students: " + attendance.size());
    }


    // 4. FEE PAYMENT AND PENDING BALANCE REPORT

    public void displayFeePaymentReport() {

        ArrayList<String[]> fees =
                reportsDAO.getFeePaymentReport();

        double totalFee = 0;
        double totalPaid = 0;
        double totalPending = 0;

        System.out.println("\n================ FEE PAYMENT REPORT ================\n");

        System.out.printf("%-16s %-20s %-16s %12s %12s %12s %-10s%n",
                "Register No", "Student Name", "Fee Type",
                "Total", "Paid", "Pending", "Status");

        System.out.println(
                "------------------------------------------------------------------------------------------------");

        for (String[] f : fees) {

            double feeAmount = Double.parseDouble(f[3]);
            double paidAmount = Double.parseDouble(f[4]);
            double pendingAmount = Double.parseDouble(f[5]);

            totalFee += feeAmount;
            totalPaid += paidAmount;
            totalPending += pendingAmount;

            System.out.printf("%-16s %-20s %-16s %12.2f %12.2f %12.2f %-10s%n",
                    f[0],
                    format(f[1], 20),
                    format(f[2], 16),
                    feeAmount,
                    paidAmount,
                    pendingAmount,
                    f[6].toUpperCase());
        }

        System.out.println(
                "------------------------------------------------------------------------------------------------");

        System.out.printf("%-54s %12.2f %12.2f %12.2f%n",
                "TOTAL:",
                totalFee,
                totalPaid,
                totalPending);

        System.out.println("\nTotal Fee Records: " + fees.size());
    }
}