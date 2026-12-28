package Manager;

import java.util.ArrayList;

import Model.Subject;
import DAO.SubjectDAO;

public class SubjectManager {

    private ArrayList<Subject> subjects = new ArrayList<>();
    private SubjectDAO subjectDAO = new SubjectDAO();

    // Load subjects from MySQL into ArrayList
    public SubjectManager() {
        subjects = subjectDAO.getAllSubjects();

        System.out.println(
                "Total subjects loaded into ArrayList: " + subjects.size());
    }

    // VALIDATE SUBJECT
    public boolean validateSubject(Subject subject) {

        if (subject.getSubjectCode() == null ||
                !subject.getSubjectCode().matches("[A-Za-z0-9-]+")) {

            System.out.println("Invalid subject code!");
            return false;
        }

        if (subject.getSubjectName() == null ||
                !subject.getSubjectName().matches("[a-zA-Z0-9 ]+")) {

            System.out.println("Invalid subject name!");
            return false;
        }

        if (subject.getSemester() < 1 || subject.getSemester() > 8) {

            System.out.println("Semester must be between 1 and 8!");
            return false;
        }

        if (subject.getCredits() <= 0 || subject.getCredits() > 10) {

            System.out.println("Credits must be between 1 and 10!");
            return false;
        }

        if (subject.getCourseId() <= 0) {

            System.out.println("Invalid course ID!");
            return false;
        }

        return true;
    }

    // 1. ADD SUBJECT
    public void addSubject(Subject subject) {

        System.out.println("\n========== ADD SUBJECT ==========");

        if (!validateSubject(subject)) {
            System.out.println("Subject registration failed!");
            return;
        }

        boolean saved = subjectDAO.addSubject(subject);

        if (saved) {
            subjects = subjectDAO.getAllSubjects();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // 2. VIEW SUBJECTS
    public void viewSubjects() {

        System.out.println("\n========== SUBJECT DETAILS ==========");

        if (subjects.isEmpty()) {
            System.out.println("No subjects available!");
            return;
        }

        for (Subject subject : subjects) {
            System.out.println(subject);
        }
    }

    // 3. SEARCH SUBJECT
    public void searchSubject(int subjectId) {

        System.out.println("\n========== SEARCH SUBJECT ==========");

        boolean found = false;

        for (Subject subject : subjects) {

            if (subject.getSubjectId() == subjectId) {

                System.out.println(subject);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Subject not found!");
        }
    }

    // 4. UPDATE SUBJECT
    public void updateSubject(int subjectId, String subjectCode,
            String subjectName, int semester, int credits, int courseId) {

        System.out.println("\n========== UPDATE SUBJECT ==========");

        Subject subject = new Subject(subjectId, subjectCode,
                subjectName, semester, credits, courseId);

        if (!validateSubject(subject)) {
            return;
        }

        boolean updated = subjectDAO.updateSubject(
                subjectId, subjectCode, subjectName,
                semester, credits, courseId);

        if (updated) {
            subjects = subjectDAO.getAllSubjects();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // 5. DELETE SUBJECT
    public void deleteSubject(int subjectId) {

        System.out.println("\n========== DELETE SUBJECT ==========");

        boolean deleted = subjectDAO.deleteSubject(subjectId);

        if (deleted) {
            subjects = subjectDAO.getAllSubjects();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }
}