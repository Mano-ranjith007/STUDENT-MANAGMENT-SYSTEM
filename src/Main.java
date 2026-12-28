import Manager.AttendanceManager;
import Manager.CourseManager;
import Manager.DashboardManager;
import Manager.DepartmentManager;
import Manager.ExaminationManager;
import Manager.FacultyManager;
import Manager.FeeManager;
import Manager.MarksManager;
import Manager.ReportsManager;
import Manager.StudentManager;
import Manager.SubjectManager;
import Model.Attendance;
import Model.Course;
import Model.Department;
import Model.Examination;
import Model.Faculty;
import Model.Marks;
import Model.Student;
import Model.Subject;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static StudentManager studentManager = new StudentManager();
    static DepartmentManager departmentManager = new DepartmentManager();
    static CourseManager courseManager = new CourseManager();
    static SubjectManager subjectManager = new SubjectManager();
    static FacultyManager facultyManager = new FacultyManager();
    static AttendanceManager attendanceManager = new AttendanceManager();
    static ExaminationManager examinationManager = new ExaminationManager();
    static MarksManager marksManager = new MarksManager();
    static FeeManager feeManager = new FeeManager();
    static DashboardManager dashboardManager = new DashboardManager();
    static ReportsManager reportsManager = new ReportsManager();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Student Management");
            System.out.println("2. Department Management");
            System.out.println("3. Course Management");
            System.out.println("4. Subject Management");
            System.out.println("5. Faculty Management");
            System.out.println("6. Attendance Management");
            System.out.println("7. Examination Management");
            System.out.println("8. Marks Management");
            System.out.println("9. Fee Management");
            System.out.println("10. Dashboard");
            System.out.println("11. Reports");
            System.out.println("12. Exit");
            System.out.println("====================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    studentMenu();
                    break;

                case 2:
                    departmentMenu();
                    break;

                case 3:
                    courseMenu();
                    break;

                case 4:
                    subjectMenu();
                    break;

                case 5:
                    facultyMenu();
                    break;

                case 6:
                    attendanceMenu();
                    break;

                case 7:
                    examinationMenu();
                    break;

                case 8:
                    marksMenu();
                    break;

                case 9:
                    feeMenu();
                    break;

                case 10:
                    dashboardManager.displayDashboard();
                    break;

                case 11:
                    reportsMenu();
                    break;

                case 12:
                    System.out.println(
                            "Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 12);

        sc.close();
    }

    // ==========================================
    // STUDENT MANAGEMENT
    // ==========================================

    public static void studentMenu() {

        int choice;

        do {
            System.out.println("\n========== STUDENT MANAGEMENT ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Register Number: ");
                    String registerNumber = sc.nextLine();

                    System.out.print("Student Name: ");
                    String studentName = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Date of Birth (YYYY-MM-DD): ");
                    LocalDate dob = LocalDate.parse(sc.nextLine());

                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    System.out.print("Admission Date (YYYY-MM-DD): ");
                    LocalDate admissionDate = LocalDate.parse(sc.nextLine());

                    System.out.print("Department ID: ");
                    int departmentId = sc.nextInt();

                    System.out.print("Course ID: ");
                    int courseId = sc.nextInt();

                    Student student = new Student(
                            0, registerNumber, studentName, email,
                            phone, gender, dob, address,
                            admissionDate, departmentId, courseId);

                    studentManager.addStudent(student);
                    break;

                case 2:
                    studentManager.viewStudents();
                    break;

                case 3:

                    System.out.print("Enter Register Number: ");
                    String searchRegister = sc.nextLine();

                    studentManager.searchStudent(searchRegister);
                    break;

                case 4:

                    System.out.print("Enter Register Number: ");
                    String updateRegister = sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    studentManager.updateStudent(
                            updateRegister, newName, newEmail);
                    break;

                case 5:

                    System.out.print("Enter Register Number: ");
                    String deleteRegister = sc.nextLine();

                    studentManager.deleteStudent(deleteRegister);
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ==========================================
    // DEPARTMENT MANAGEMENT
    // ==========================================

    public static void departmentMenu() {

        int choice;

        do {
            System.out.println("\n========== DEPARTMENT MANAGEMENT ==========");
            System.out.println("1. Add Department");
            System.out.println("2. View Departments");
            System.out.println("3. Search Department");
            System.out.println("4. Update Department");
            System.out.println("5. Delete Department");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Department Name: ");
                    String departmentName = sc.nextLine();

                    System.out.print("Department Code: ");
                    String departmentCode = sc.nextLine();

                    System.out.print("HOD Name: ");
                    String hodName = sc.nextLine();

                    Department department = new Department(
                            0, departmentName, departmentCode, hodName);

                    departmentManager.addDepartment(department);
                    break;

                case 2:
                    departmentManager.viewDepartments();
                    break;

                case 3:

                    System.out.print("Enter Department ID: ");
                    int searchDepartmentId = sc.nextInt();

                    departmentManager.searchDepartment(searchDepartmentId);
                    break;

                case 4:

                    System.out.print("Enter Department ID: ");
                    int updateDepartmentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Department Name: ");
                    String newDepartmentName = sc.nextLine();

                    System.out.print("New Department Code: ");
                    String newDepartmentCode = sc.nextLine();

                    System.out.print("New HOD Name: ");
                    String newHodName = sc.nextLine();

                    departmentManager.updateDepartment(
                            updateDepartmentId,
                            newDepartmentName,
                            newDepartmentCode,
                            newHodName);
                    break;

                case 5:

                    System.out.print("Enter Department ID: ");
                    int deleteDepartmentId = sc.nextInt();

                    departmentManager.deleteDepartment(deleteDepartmentId);
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ==========================================
    // COURSE MANAGEMENT
    // ==========================================

    public static void courseMenu() {

        int choice;

        do {
            System.out.println("\n========== COURSE MANAGEMENT ==========");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Course Name: ");
                    String courseName = sc.nextLine();

                    System.out.print("Course Code: ");
                    String courseCode = sc.nextLine();

                    System.out.print("Duration (Years): ");
                    int duration = sc.nextInt();

                    System.out.print("Department ID: ");
                    int courseDepartmentId = sc.nextInt();

                    Course course = new Course(
                            0, courseName, courseCode,
                            duration, courseDepartmentId);

                    courseManager.addCourse(course);
                    break;

                case 2:
                    courseManager.viewCourses();
                    break;

                case 3:

                    System.out.print("Enter Course ID: ");
                    int searchCourseId = sc.nextInt();

                    courseManager.searchCourse(searchCourseId);
                    break;

                case 4:

                    System.out.print("Enter Course ID: ");
                    int updateCourseId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Course Name: ");
                    String newCourseName = sc.nextLine();

                    System.out.print("New Course Code: ");
                    String newCourseCode = sc.nextLine();

                    System.out.print("New Duration: ");
                    int newDuration = sc.nextInt();

                    System.out.print("New Department ID: ");
                    int newCourseDepartmentId = sc.nextInt();

                    courseManager.updateCourse(
                            updateCourseId,
                            newCourseName,
                            newCourseCode,
                            newDuration,
                            newCourseDepartmentId);
                    break;

                case 5:

                    System.out.print("Enter Course ID: ");
                    int deleteCourseId = sc.nextInt();

                    courseManager.deleteCourse(deleteCourseId);
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ==========================================
    // SUBJECT MANAGEMENT
    // ==========================================

    public static void subjectMenu() {

        int choice;

        do {
            System.out.println("\n========== SUBJECT MANAGEMENT ==========");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Search Subject");
            System.out.println("4. Update Subject");
            System.out.println("5. Delete Subject");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Subject Code: ");
                    String subjectCode = sc.nextLine();

                    System.out.print("Subject Name: ");
                    String subjectName = sc.nextLine();

                    System.out.print("Semester: ");
                    int semester = sc.nextInt();

                    System.out.print("Credits: ");
                    int credits = sc.nextInt();

                    System.out.print("Course ID: ");
                    int subjectCourseId = sc.nextInt();

                    Subject subject = new Subject(
                            0, subjectCode, subjectName,
                            semester, credits, subjectCourseId);

                    subjectManager.addSubject(subject);
                    break;

                case 2:
                    subjectManager.viewSubjects();
                    break;

                case 3:

                    System.out.print("Enter Subject ID: ");
                    int searchSubjectId = sc.nextInt();

                    subjectManager.searchSubject(searchSubjectId);
                    break;

                case 4:

                    System.out.print("Enter Subject ID: ");
                    int updateSubjectId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Subject Code: ");
                    String newSubjectCode = sc.nextLine();

                    System.out.print("New Subject Name: ");
                    String newSubjectName = sc.nextLine();

                    System.out.print("New Semester: ");
                    int newSemester = sc.nextInt();

                    System.out.print("New Credits: ");
                    int newCredits = sc.nextInt();

                    System.out.print("New Course ID: ");
                    int newSubjectCourseId = sc.nextInt();

                    subjectManager.updateSubject(
                            updateSubjectId,
                            newSubjectCode,
                            newSubjectName,
                            newSemester,
                            newCredits,
                            newSubjectCourseId);
                    break;

                case 5:

                    System.out.print("Enter Subject ID: ");
                    int deleteSubjectId = sc.nextInt();

                    subjectManager.deleteSubject(deleteSubjectId);
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ==========================================
    // FACULTY MANAGEMENT
    // ==========================================

    public static void facultyMenu() {

        int choice;

        do {
            System.out.println("\n========== FACULTY MANAGEMENT ==========");
            System.out.println("1. Add Faculty");
            System.out.println("2. View Faculty");
            System.out.println("3. Search Faculty");
            System.out.println("4. Update Faculty");
            System.out.println("5. Delete Faculty");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Employee ID: ");
                    String employeeId = sc.nextLine();

                    System.out.print("Faculty Name: ");
                    String facultyName = sc.nextLine();

                    System.out.print("Email: ");
                    String facultyEmail = sc.nextLine();

                    System.out.print("Phone: ");
                    String facultyPhone = sc.nextLine();

                    System.out.print("Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Department ID: ");
                    int facultyDepartmentId = sc.nextInt();

                    Faculty faculty = new Faculty(
                            0, employeeId, facultyName,
                            facultyEmail, facultyPhone,
                            designation, facultyDepartmentId);

                    facultyManager.addFaculty(faculty);
                    break;

                case 2:
                    facultyManager.viewFaculty();
                    break;

                case 3:

                    System.out.print("Enter Faculty ID: ");
                    int searchFacultyId = sc.nextInt();

                    facultyManager.searchFaculty(searchFacultyId);
                    break;

                case 4:

                    System.out.print("Enter Faculty ID: ");
                    int updateFacultyId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Employee ID: ");
                    String newEmployeeId = sc.nextLine();

                    System.out.print("New Faculty Name: ");
                    String newFacultyName = sc.nextLine();

                    System.out.print("New Email: ");
                    String newFacultyEmail = sc.nextLine();

                    System.out.print("New Phone: ");
                    String newFacultyPhone = sc.nextLine();

                    System.out.print("New Designation: ");
                    String newDesignation = sc.nextLine();

                    System.out.print("New Department ID: ");
                    int newFacultyDepartmentId = sc.nextInt();

                    facultyManager.updateFaculty(
                            updateFacultyId,
                            newEmployeeId,
                            newFacultyName,
                            newFacultyEmail,
                            newFacultyPhone,
                            newDesignation,
                            newFacultyDepartmentId);
                    break;

                case 5:

                    System.out.print("Enter Faculty ID: ");
                    int deleteFacultyId = sc.nextInt();

                    facultyManager.deleteFaculty(deleteFacultyId);
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ==========================================
    // ATTENDANCE MANAGEMENT
    // ==========================================

    public static void attendanceMenu() {

        int choice;

        do {
            System.out.println("\n========== ATTENDANCE MANAGEMENT ==========");
            System.out.println("1. Add Attendance");
            System.out.println("2. View All Attendance");
            System.out.println("3. Search Attendance");
            System.out.println("4. Update Attendance");
            System.out.println("5. Delete Attendance");
            System.out.println("6. Calculate Attendance Percentage");
            System.out.println("7. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Enter Subject ID: ");
                    int subjectId = sc.nextInt();

                    System.out.print("Enter Attendance Date (yyyy-mm-dd): ");
                    LocalDate date = LocalDate.parse(sc.next());

                    System.out.print("Enter Status (PRESENT/ABSENT): ");
                    String status = sc.next();

                    System.out.print("Enter Faculty ID: ");
                    int facultyId = sc.nextInt();

                    Attendance attendance = new Attendance(
                            0, studentId, subjectId,
                            date, status, facultyId);

                    attendanceManager.addAttendance(attendance);
                    break;
                }

                case 2:
                    attendanceManager.viewAttendance();
                    break;

                case 3: {

                    System.out.print("Enter Attendance ID: ");
                    int id = sc.nextInt();

                    attendanceManager.searchAttendance(id);
                    break;
                }

                case 4: {

                    System.out.print("Enter Attendance ID to update: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Enter Subject ID: ");
                    int subjectId = sc.nextInt();

                    System.out.print("Enter Attendance Date (yyyy-mm-dd): ");
                    LocalDate date = LocalDate.parse(sc.next());

                    System.out.print("Enter Status (PRESENT/ABSENT): ");
                    String status = sc.next();

                    System.out.print("Enter Faculty ID: ");
                    int facultyId = sc.nextInt();

                    attendanceManager.updateAttendance(
                            id, studentId, subjectId,
                            date, status, facultyId);
                    break;
                }

                case 5: {

                    System.out.print("Enter Attendance ID to delete: ");
                    int id = sc.nextInt();

                    attendanceManager.deleteAttendance(id);
                    break;
                }

                case 6: {

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Enter Subject ID: ");
                    int subjectId = sc.nextInt();

                    attendanceManager.viewAttendancePercentage(
                            studentId, subjectId);
                    break;
                }

                case 7:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }


    // ==========================================
    // EXAMINATION MANAGEMENT
    // ==========================================

    public static void examinationMenu() {

        int choice;

        do {
            System.out.println("\n========== EXAMINATION MANAGEMENT ==========");
            System.out.println("1. Add Examination");
            System.out.println("2. View All Examinations");
            System.out.println("3. Search Examination");
            System.out.println("4. Update Examination");
            System.out.println("5. Delete Examination");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: {
                    System.out.print("Exam Name: ");
                    String examName = sc.nextLine();

                    System.out.print("Exam Type (Internal/End Semester): ");
                    String examType = sc.nextLine();

                    System.out.print("Semester: ");
                    int semester = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Academic Year (YYYY-YYYY): ");
                    String academicYear = sc.nextLine();

                    System.out.print("Exam Date (YYYY-MM-DD): ");
                    LocalDate examDate = LocalDate.parse(sc.nextLine());

                    System.out.print("Course ID: ");
                    int courseId = sc.nextInt();

                    Examination examination = new Examination(
                            0, examName, examType, semester,
                            academicYear, examDate, courseId);

                    examinationManager.addExamination(examination);
                    break;
                }

                case 2:
                    examinationManager.viewExaminations();
                    break;

                case 3: {
                    System.out.print("Enter Exam ID: ");
                    int examId = sc.nextInt();

                    examinationManager.searchExamination(examId);
                    break;
                }

                case 4: {
                    System.out.print("Enter Exam ID to update: ");
                    int examId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Exam Name: ");
                    String examName = sc.nextLine();

                    System.out.print("New Exam Type: ");
                    String examType = sc.nextLine();

                    System.out.print("New Semester: ");
                    int semester = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Academic Year (YYYY-YYYY): ");
                    String academicYear = sc.nextLine();

                    System.out.print("New Exam Date (YYYY-MM-DD): ");
                    LocalDate examDate = LocalDate.parse(sc.nextLine());

                    System.out.print("New Course ID: ");
                    int courseId = sc.nextInt();

                    examinationManager.updateExamination(
                            examId, examName, examType, semester,
                            academicYear, examDate, courseId);
                    break;
                }

                case 5: {
                    System.out.print("Enter Exam ID to delete: ");
                    int examId = sc.nextInt();

                    examinationManager.deleteExamination(examId);
                    break;
                }

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }



    // ==========================================
    // MARKS MANAGEMENT
    // ==========================================

    public static void marksMenu() {

        int choice;

        do {
            System.out.println("\n========== MARKS MANAGEMENT ==========");
            System.out.println("1. Add Marks");
            System.out.println("2. View All Marks");
            System.out.println("3. Search Marks");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Marks");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Enter Subject ID: ");
                    int subjectId = sc.nextInt();

                    System.out.print("Enter Exam ID: ");
                    int examId = sc.nextInt();

                    System.out.print("Enter Marks Obtained: ");
                    double marksObtained = sc.nextDouble();

                    System.out.print("Enter Maximum Marks: ");
                    double maxMarks = sc.nextDouble();

                    System.out.print("Enter Grade (A+, A, B+, B, C+, C, D, F): ");
                    String grade = sc.next();

                    Marks marks = new Marks(
                            0, studentId, subjectId, examId,
                            marksObtained, maxMarks, grade);

                    marksManager.addMarks(marks);
                    break;
                }

                case 2:
                    marksManager.viewMarks();
                    break;

                case 3: {
                    System.out.print("Enter Mark ID: ");
                    int markId = sc.nextInt();

                    marksManager.searchMarks(markId);
                    break;
                }

                case 4: {
                    System.out.print("Enter Mark ID to update: ");
                    int markId = sc.nextInt();

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Enter Subject ID: ");
                    int subjectId = sc.nextInt();

                    System.out.print("Enter Exam ID: ");
                    int examId = sc.nextInt();

                    System.out.print("Enter Marks Obtained: ");
                    double marksObtained = sc.nextDouble();

                    System.out.print("Enter Maximum Marks: ");
                    double maxMarks = sc.nextDouble();

                    System.out.print("Enter Grade (A+, A, B+, B, C+, C, D, F): ");
                    String grade = sc.next();

                    Marks marks = new Marks(
                            markId, studentId, subjectId, examId,
                            marksObtained, maxMarks, grade);

                    marksManager.updateMarks(marks);
                    break;
                }

                case 5: {
                    System.out.print("Enter Mark ID to delete: ");
                    int markId = sc.nextInt();

                    marksManager.deleteMarks(markId);
                    break;
                }

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }


    // ==========================================
    // FEE MANAGEMENT
    // ==========================================

    public static void feeMenu() {

        int choice;

        do {
            System.out.println("\n========== FEE MANAGEMENT ==========");
            System.out.println("1. Add Fee");
            System.out.println("2. View All Fees");
            System.out.println("3. Search Fee");
            System.out.println("4. Update Fee");
            System.out.println("5. Delete Fee");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: {
                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Fee Type: ");
                    String feeType = sc.nextLine();

                    System.out.print("Enter Total Amount: ");
                    double totalAmount = sc.nextDouble();

                    System.out.print("Enter Paid Amount: ");
                    double paidAmount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Payment Date (YYYY-MM-DD): ");
                    LocalDate paymentDate = LocalDate.parse(sc.nextLine());

                    feeManager.addFee(studentId, feeType, totalAmount,
                            paidAmount, paymentDate);
                    break;
                }

                case 2:
                    feeManager.viewAllFees();
                    break;

                case 3: {
                    System.out.print("Enter Fee ID: ");
                    int feeId = sc.nextInt();

                    feeManager.searchFee(feeId);
                    break;
                }

                case 4: {
                    System.out.print("Enter Fee ID to update: ");
                    int feeId = sc.nextInt();

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Fee Type: ");
                    String feeType = sc.nextLine();

                    System.out.print("Enter Total Amount: ");
                    double totalAmount = sc.nextDouble();

                    System.out.print("Enter Paid Amount: ");
                    double paidAmount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Payment Date (YYYY-MM-DD): ");
                    LocalDate paymentDate = LocalDate.parse(sc.nextLine());

                    feeManager.updateFee(feeId, studentId, feeType,
                            totalAmount, paidAmount, paymentDate);
                    break;
                }

                case 5: {
                    System.out.print("Enter Fee ID to delete: ");
                    int feeId = sc.nextInt();

                    feeManager.deleteFee(feeId);
                    break;
                }

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }


    // ==========================================
    // REPORTS
    // ==========================================

    public static void reportsMenu() {

        int choice;

        do {
            System.out.println("\n========== REPORTS ==========");
            System.out.println("1. Student Details Report");
            System.out.println("2. Student Marks and Grades Report");
            System.out.println("3. Student Attendance Report");
            System.out.println("4. Fee Payment Report");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    reportsManager.displayStudentDetailsReport();
                    break;

                case 2:
                    reportsManager.displayStudentMarksReport();
                    break;

                case 3:
                    reportsManager.displayAttendanceReport();
                    break;

                case 4:
                    reportsManager.displayFeePaymentReport();
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

}
