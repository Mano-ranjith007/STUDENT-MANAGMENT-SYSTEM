package Model;

public class Faculty {

    private int facultyId;
    private String employeeId;
    private String facultyName;
    private String email;
    private String phone;
    private String designation;
    private int departmentId;

    public Faculty(int facultyId, String employeeId,
            String facultyName, String email,
            String phone, String designation,
            int departmentId) {

        this.facultyId = facultyId;
        this.employeeId = employeeId;
        this.facultyName = facultyName;
        this.email = email;
        this.phone = phone;
        this.designation = designation;
        this.departmentId = departmentId;
    }

    public int getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(int facultyId) {
        this.facultyId = facultyId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    @Override
    public String toString() {

        return "\nFaculty ID: " + facultyId
                + "\nEmployee ID: " + employeeId
                + "\nFaculty Name: " + facultyName
                + "\nEmail: " + email
                + "\nPhone: " + phone
                + "\nDesignation: " + designation
                + "\nDepartment ID: " + departmentId
                + "\n";
    }
}