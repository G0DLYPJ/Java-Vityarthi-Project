package edu.ccrm.cli;

import edu.ccrm.domain.*;
import edu.ccrm.io.BackupService;
import edu.ccrm.io.ImportExportService;
import edu.ccrm.service.*;
import edu.ccrm.util.RecursiveUtil;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * MainMenu is the primary entry point and user interface for the CCRM application.
 * It provides a console-based menu to interact with all the functionalities of the system.
 */
public class MainMenu {

    // Services that manage business logic
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
    private static final TranscriptService transcriptService = new TranscriptService();
    private static final ImportExportService importExportService = new ImportExportService(studentService, courseService);
    private static final BackupService backupService = new BackupService();

    private static final Scanner scanner = new Scanner(System.in);

    /**
     * The main method that starts the application.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        System.out.println("Welcome to the Campus Course & Records Manager (CCRM)");

        // Initial data loading
        importExportService.importStudents();
        importExportService.importCourses();
        System.out.println("Initial data loaded.");

        boolean exit = false;
        while (!exit) {
            printMainMenu();
            int choice = getUserChoice();
            switch (choice) {
                case 1:
                    manageStudents();
                    break;
                case 2:
                    manageCourses();
                    break;
                case 3:
                    manageEnrollment();
                    break;
                case 4:
                    manageGrades();
                    break;
                case 5:
                    viewReports();
                    break;
                case 6:
                    handleDataUtilities();
                    break;
                case 7:
                    printJavaPlatformInfo();
                    break;
                case 0:
                    exit = true;
                    System.out.println("Exporting data before exit...");
                    importExportService.exportStudents();
                    importExportService.exportCourses();
                    System.out.println("Thank you for using CCRM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollment");
        System.out.println("4. Manage Grades");
        System.out.println("5. View Reports");
        System.out.println("6. Data Utilities (Import/Export/Backup)");
        System.out.println("7. Show Java Platform Info");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Invalid choice
        }
    }

    // Handlers for each menu option
    private static void manageStudents() {
        System.out.println("\n--- Student Management ---");
        studentService.listAllStudents();
        // Further options like add/update student can be implemented here.
    }

    private static void manageCourses() {
        System.out.println("\n--- Course Management ---");
        courseService.listAllCourses();
        // Further options like add/update/search course can be implemented here.
    }

    private static void manageEnrollment() {
         System.out.println("\n--- Course Enrollment ---");
        System.out.print("Enter Student Registration No: ");
        String regNo = scanner.nextLine();
        System.out.print("Enter Course Code: ");
        String courseCode = scanner.nextLine();
        try {
            enrollmentService.enrollStudent(regNo, courseCode);
            System.out.println("Enrollment successful!");
        } catch (Exception e) {
            System.err.println("Enrollment failed: " + e.getMessage());
        }
    }

    private static void manageGrades() {
        System.out.println("\n--- Grade Management ---");
        System.out.print("Enter Student Registration No: ");
        String regNo = scanner.nextLine();
        System.out.print("Enter Course Code: ");
        String courseCode = scanner.nextLine();
        System.out.print("Enter Grade (S, A, B, C, D, F): ");
        String gradeStr = scanner.nextLine().toUpperCase();
        try {
            Grade grade = Grade.valueOf(gradeStr);
            enrollmentService.assignGrade(regNo, courseCode, grade);
            System.out.println("Grade assigned successfully!");
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid grade entered.");
        } catch (Exception e) {
            System.err.println("Failed to assign grade: " + e.getMessage());
        }
    }

    private static void viewReports() {
        System.out.println("\n--- Reports ---");
        System.out.print("Enter Student Registration No to view transcript: ");
        String regNo = scanner.nextLine();
        Student student = studentService.findStudentByRegNo(regNo);
        if (student != null) {
            String transcript = transcriptService.generateTranscript(student);
            System.out.println(transcript);
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void handleDataUtilities() {
        System.out.println("\n--- Data Utilities ---");
        System.out.println("1. Export All Data");
        System.out.println("2. Create Backup");
        System.out.println("3. Show Backup Size (Recursive)");
        System.out.print("Enter your choice: ");
        int choice = getUserChoice();
        switch(choice) {
            case 1:
                importExportService.exportStudents();
                importExportService.exportCourses();
                System.out.println("Data exported successfully.");
                break;
            case 2:
                try {
                    Path backupPath = backupService.createBackup();
                    System.out.println("Backup created successfully at: " + backupPath);
                } catch (Exception e) {
                    System.err.println("Backup failed: " + e.getMessage());
                }
                break;
            case 3:
                long size = RecursiveUtil.calculateDirectorySize(backupService.getBackupBasePath());
                System.out.println("Total size of all backups: " + size + " bytes.");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void printJavaPlatformInfo() {
        System.out.println("\n--- Java Platform Information ---");
        System.out.println("Java Platform, Standard Edition (Java SE): It is the core Java programming platform. It includes the Java programming language, the Java Virtual Machine (JVM), and a vast set of libraries (the Java Class Library) for general-purpose programming.");
        System.out.println("Java Platform, Enterprise Edition (Java EE): Built on top of Java SE, Java EE provides an API and runtime environment for developing and running large-scale, multi-tiered, scalable, reliable, and secure network applications.");
        System.out.println("Java Platform, Micro Edition (Java ME): Provides a lightweight, robust environment for applications running on mobile and other resource-constrained devices, like smart cards, pagers, and set-top boxes.");
    }

}