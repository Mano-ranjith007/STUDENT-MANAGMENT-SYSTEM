package Manager;

import java.util.ArrayList;

import Model.Faculty;
import DAO.FacultyDAO;

public class FacultyManager {

    private ArrayList<Faculty> facultyList = new ArrayList<>();
    private FacultyDAO facultyDAO = new FacultyDAO();

    // LOAD FACULTY FROM MYSQL
    public FacultyManager() {

        facultyList = facultyDAO.getAllFaculty();

        System.out.println(
                "Total faculty loaded into ArrayList: " + facultyList.size());
    }

    // VALIDATE FACULTY
    public boolean validateFaculty(Faculty faculty) {

        if (faculty.getEmployeeId() == null ||
                !faculty.getEmployeeId().matches("[A-Za-z0-9-]+")) {

            System.out.println("Invalid employee ID!");
            return false;
        }

        if (faculty.getFacultyName() == null ||
                !faculty.getFacultyName().matches("[a-zA-Z. ]+")) {

            System.out.println("Invalid faculty name!");
            return false;
        }

        if (faculty.getEmail() == null ||
                !faculty.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            System.out.println("Invalid email address!");
            return false;
        }

        if (faculty.getPhone() == null ||
                !faculty.getPhone().matches("[0-9]{10}")) {

            System.out.println("Phone number must contain exactly 10 digits!");
            return false;
        }

        if (faculty.getDesignation() == null ||
                !faculty.getDesignation().matches("[a-zA-Z ]+")) {

            System.out.println("Invalid designation!");
            return false;
        }

        if (faculty.getDepartmentId() <= 0) {

            System.out.println("Invalid department ID!");
            return false;
        }

        return true;
    }

    // 1. ADD FACULTY
    public void addFaculty(Faculty faculty) {

        System.out.println("\n========== ADD FACULTY ==========");

        if (!validateFaculty(faculty)) {
            System.out.println("Faculty registration failed!");
            return;
        }

        boolean saved = facultyDAO.addFaculty(faculty);

        if (saved) {

            facultyList = facultyDAO.getAllFaculty();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // 2. VIEW FACULTY
    public void viewFaculty() {

        System.out.println("\n========== FACULTY DETAILS ==========");

        if (facultyList.isEmpty()) {

            System.out.println("No faculty available!");
            return;
        }

        for (Faculty faculty : facultyList) {
            System.out.println(faculty);
        }
    }

    // 3. SEARCH FACULTY
    public void searchFaculty(int facultyId) {

        System.out.println("\n========== SEARCH FACULTY ==========");

        boolean found = false;

        for (Faculty faculty : facultyList) {

            if (faculty.getFacultyId() == facultyId) {

                System.out.println(faculty);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Faculty not found!");
        }
    }

    // 4. UPDATE FACULTY
    public void updateFaculty(int facultyId, String employeeId,
            String facultyName, String email, String phone,
            String designation, int departmentId) {

        System.out.println("\n========== UPDATE FACULTY ==========");

        Faculty faculty = new Faculty(
                facultyId, employeeId, facultyName,
                email, phone, designation, departmentId);

        if (!validateFaculty(faculty)) {
            return;
        }

        boolean updated = facultyDAO.updateFaculty(
                facultyId, employeeId, facultyName,
                email, phone, designation, departmentId);

        if (updated) {

            facultyList = facultyDAO.getAllFaculty();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // 5. DELETE FACULTY
    public void deleteFaculty(int facultyId) {

        System.out.println("\n========== DELETE FACULTY ==========");

        boolean deleted = facultyDAO.deleteFaculty(facultyId);

        if (deleted) {

            facultyList = facultyDAO.getAllFaculty();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }
}