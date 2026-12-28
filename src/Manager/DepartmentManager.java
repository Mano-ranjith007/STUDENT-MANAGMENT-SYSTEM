package Manager;

import java.util.ArrayList;

import Model.Department;
import DAO.DepartmentDAO;

public class DepartmentManager {

    private ArrayList<Department> departments = new ArrayList<>();

    private DepartmentDAO departmentDAO = new DepartmentDAO();

    // Constructor - Load departments from MySQL
    public DepartmentManager() {

        departments = departmentDAO.getAllDepartments();

        System.out.println("Total departments loaded into ArrayList: "
                + departments.size());
    }

    // Validate department details
    public boolean validateDepartment(Department department) {

        if (department.getDepartmentName() == null ||
                department.getDepartmentName().trim().isEmpty()) {

            System.out.println("Department name cannot be empty!");
            return false;
        }

        if (!department.getDepartmentName().matches("[a-zA-Z ]+")) {

            System.out.println("Department name must contain only letters!");
            return false;
        }

        if (department.getDepartmentCode() == null ||
                !department.getDepartmentCode().matches("[A-Za-z0-9-]+")) {

            System.out.println("Invalid department code!");
            return false;
        }

        if (department.getHodName() == null ||
                department.getHodName().trim().isEmpty()) {

            System.out.println("HOD name cannot be empty!");
            return false;
        }

        if (!department.getHodName().matches("[a-zA-Z. ]+")) {

            System.out.println("Invalid HOD name!");
            return false;
        }

        return true;
    }

    // Add department
    public void addDepartment(Department department) {

        if (!validateDepartment(department)) {

            System.out.println("Department registration failed!");
            return;
        }

        boolean saved = departmentDAO.addDepartment(department);

        if (saved) {

            departments = departmentDAO.getAllDepartments();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // View departments
    public void viewDepartments() {

        System.out.println("\n========== DEPARTMENT DETAILS ==========");

        if (departments.isEmpty()) {

            System.out.println("No departments available!");
            return;
        }

        for (Department department : departments) {

            System.out.println(department);
        }
    }

    // Search department using ArrayList
    public void searchDepartment(int departmentId) {

        System.out.println("\n========== SEARCH DEPARTMENT ==========");

        boolean found = false;

        for (Department department : departments) {

            if (department.getDepartmentId() == departmentId) {

                System.out.println(department);

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("Department not found!");
        }
    }

    // Update department
    public void updateDepartment(int departmentId,
            String departmentName,
            String departmentCode,
            String hodName) {

        System.out.println("\n========== UPDATE DEPARTMENT ==========");

        Department updatedDepartment = new Department(
                departmentId,
                departmentName,
                departmentCode,
                hodName);

        if (!validateDepartment(updatedDepartment)) {
            return;
        }

        boolean updated = departmentDAO.updateDepartment(
                departmentId,
                departmentName,
                departmentCode,
                hodName);

        if (updated) {

            departments = departmentDAO.getAllDepartments();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }

    // Delete department
    public void deleteDepartment(int departmentId) {

        System.out.println("\n========== DELETE DEPARTMENT ==========");

        boolean deleted = departmentDAO.deleteDepartment(departmentId);

        if (deleted) {

            departments = departmentDAO.getAllDepartments();

            System.out.println("ArrayList synchronized with MySQL!");
        }
    }
}