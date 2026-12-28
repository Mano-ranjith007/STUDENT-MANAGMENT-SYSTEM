package Model;

public class Department {

    private int departmentId;
    private String departmentName;
    private String departmentCode;
    private String hodName;

    // Constructor
    public Department(int departmentId, String departmentName,
            String departmentCode, String hodName) {

        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
        this.hodName = hodName;
    }

    // Getters
    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public String getHodName() {
        return hodName;
    }

    // Setters
    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public void setHodName(String hodName) {
        this.hodName = hodName;
    }

    // Display department details
    @Override
    public String toString() {

        return "\nDepartment ID: " + departmentId
                + "\nDepartment Name: " + departmentName
                + "\nDepartment Code: " + departmentCode
                + "\nHOD Name: " + hodName
                + "\n";
    }
}