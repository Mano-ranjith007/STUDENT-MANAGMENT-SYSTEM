package Manager;

import java.util.ArrayList;
import java.time.LocalDate;
import java.sql.Date;

import Model.Examination;
import DAO.ExaminationDAO;

public class ExaminationManager {

    private ArrayList<Examination> examinations = new ArrayList<>();
    private ExaminationDAO examinationDAO = new ExaminationDAO();

    // Constructor
    public ExaminationManager() {
        examinations = examinationDAO.getAllExaminations();

        System.out.println("Total examinations loaded into ArrayList: "
                + examinations.size());
    }

    // Validate Examination
    public boolean validateExamination(Examination examination) {

        if (examination.getExamName() == null ||
                !examination.getExamName().matches("[a-zA-Z0-9 -]+")) {

            System.out.println("Invalid examination name!");
            return false;
        }

        if (examination.getExamType() == null ||
                examination.getExamType().trim().isEmpty()) {

            System.out.println("Examination type cannot be empty!");
            return false;
        }

        if (examination.getSemester() < 1 ||
                examination.getSemester() > 8) {

            System.out.println("Semester must be between 1 and 8!");
            return false;
        }

        if (examination.getAcademicYear() == null ||
                !examination.getAcademicYear().matches("\\d{4}-\\d{4}")) {

            System.out.println("Invalid academic year! Example: 2026-2027");
            return false;
        }

        if (examination.getExamDate() == null) {

            System.out.println("Examination date cannot be empty!");
            return false;
        }

        if (examination.getCourseId() <= 0) {

            System.out.println("Invalid course ID!");
            return false;
        }

        return true;
    }

    // 1. Add Examination
    public void addExamination(Examination examination) {

        if (!validateExamination(examination)) {
            System.out.println("Examination registration failed!");
            return;
        }

        boolean saved = examinationDAO.addExamination(examination);

        if (saved) {
            examinations = examinationDAO.getAllExaminations();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // 2. View All Examinations
    public void viewExaminations() {

        System.out.println("\n========== EXAMINATION DETAILS ==========");

        if (examinations.isEmpty()) {
            System.out.println("No examinations available!");
            return;
        }

        for (Examination examination : examinations) {
            System.out.println(examination);
        }
    }

    // 3. Search Examination
    public void searchExamination(int examId) {

        System.out.println("\n========== SEARCH EXAMINATION ==========");

        for (Examination examination : examinations) {

            if (examination.getExamId() == examId) {
                System.out.println(examination);
                return;
            }
        }

        System.out.println("Examination not found!");
    }

    // 4. Update Examination
    public void updateExamination(int examId, String examName,
            String examType, int semester, String academicYear,
            LocalDate examDate, int courseId) {

        System.out.println("\n========== UPDATE EXAMINATION ==========");

        Examination examination = new Examination(
                examId,
                examName,
                examType,
                semester,
                academicYear,
                examDate,
                courseId
        );

        if (!validateExamination(examination)) {
            System.out.println("Examination update failed!");
            return;
        }

        boolean updated = examinationDAO.updateExamination(
                examId,
                examName,
                examType,
                semester,
                academicYear,
                Date.valueOf(examDate),
                courseId
        );

        if (updated) {
            examinations = examinationDAO.getAllExaminations();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // 5. Delete Examination
    public void deleteExamination(int examId) {

        System.out.println("\n========== DELETE EXAMINATION ==========");

        boolean deleted = examinationDAO.deleteExamination(examId);

        if (deleted) {
            examinations = examinationDAO.getAllExaminations();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }
}