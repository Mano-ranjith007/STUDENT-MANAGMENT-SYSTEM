package Manager;

import Model.Marks;
import DAO.MarksDAO;

import java.util.ArrayList;

public class MarksManager {

    private ArrayList<Marks> marksList;
    private MarksDAO marksDAO;

    // Constructor
    public MarksManager() {

        marksDAO = new MarksDAO();
        marksList = marksDAO.getAllMarks();

        System.out.println("Marks records loaded: " + marksList.size());
    }

    // Validation
    private boolean validateMarks(Marks marks) {

        if (marks.getStudentId() <= 0 ||
            marks.getSubjectId() <= 0 ||
            marks.getExamId() <= 0) {

            System.out.println("Student ID, Subject ID and Exam ID must be positive!");
            return false;
        }

        if (marks.getMarksObtained() < 0 ||
            marks.getMaxMarks() <= 0 ||
            marks.getMarksObtained() > marks.getMaxMarks()) {

            System.out.println("Invalid marks! Check obtained marks and maximum marks.");
            return false;
        }

        if (marks.getGrade() == null ||
            !marks.getGrade().matches("A\\+?|B\\+?|C\\+?|D|F")) {

            System.out.println("Invalid grade! Use A+, A, B+, B, C+, C, D or F.");
            return false;
        }

        return true;
    }

    // 1. Add Marks
    public void addMarks(Marks marks) {

        if (!validateMarks(marks)) {
            return;
        }

        if (marksDAO.addMarks(marks)) {

            marksList = marksDAO.getAllMarks();
        }
    }

    // 2. View Marks
    public void viewMarks() {

        if (marksList.isEmpty()) {
            System.out.println("No marks records found!");
            return;
        }

        for (Marks marks : marksList) {
            System.out.println("-------------------------");
            System.out.println(marks);
        }
    }

    // 3. Search Marks
    public void searchMarks(int markId) {

        for (Marks marks : marksList) {

            if (marks.getMarkId() == markId) {
                System.out.println(marks);
                return;
            }
        }

        System.out.println("Marks record not found!");
    }

    // 4. Update Marks
    public void updateMarks(Marks marks) {

        if (!validateMarks(marks)) {
            return;
        }

        boolean updated = marksDAO.updateMarks(
                marks.getMarkId(),
                marks.getStudentId(),
                marks.getSubjectId(),
                marks.getExamId(),
                marks.getMarksObtained(),
                marks.getMaxMarks(),
                marks.getGrade()
        );

        if (updated) {
            marksList = marksDAO.getAllMarks();
        }
    }

    // 5. Delete Marks
    public void deleteMarks(int markId) {

        boolean deleted = marksDAO.deleteMarks(markId);

        if (deleted) {
            marksList = marksDAO.getAllMarks();
        }
    }
}