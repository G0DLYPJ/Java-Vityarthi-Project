package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.StudentService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Handles importing and exporting data from/to CSV-like text files using NIO.2 and Streams.
 */
public class ImportExportService {

    private final Path dataFolderPath;
    private final StudentService studentService;
    private final CourseService courseService;
    
    private final Path studentsFilePath;
    private final Path coursesFilePath;

    public ImportExportService(StudentService studentService, CourseService courseService) {
        this.dataFolderPath = AppConfig.getInstance().getDataFolderPath();
        this.studentService = studentService;
        this.courseService = courseService;
        this.studentsFilePath = dataFolderPath.resolve("students.csv");
        this.coursesFilePath = dataFolderPath.resolve("courses.csv");
        
        try {
             Files.createDirectories(dataFolderPath);
        } catch(IOException e) {
            System.err.println("Could not create data directory.");
            e.printStackTrace();
        }
    }

    /**
     * Imports students from the students.csv file.
     */
    public void importStudents() {
        if (!Files.exists(studentsFilePath)) {
            System.out.println("students.csv not found. Skipping import.");
            return;
        }
        try (Stream<String> lines = Files.lines(studentsFilePath)) {
            lines.skip(1) // Skip header
                 .map(line -> line.split(","))
                 .forEach(parts -> {
                     Student student = new Student(
                         Integer.parseInt(parts[0]),
                         new Name(parts[1], parts[2]),
                         parts[3],
                         parts[4]
                     );
                     studentService.addStudent(student);
                 });
            System.out.println("Successfully imported " + studentService.getAllStudents().size() + " students.");
        } catch (IOException e) {
            System.err.println("Error reading students file: " + e.getMessage());
        }
    }

    /**
     * Imports courses from the courses.csv file.
     */
    public void importCourses() {
         if (!Files.exists(coursesFilePath)) {
            System.out.println("courses.csv not found. Skipping import.");
            return;
        }
        try (Stream<String> lines = Files.lines(coursesFilePath)) {
            lines.skip(1) // Skip header
                 .map(line -> line.split(","))
                 .forEach(parts -> {
                     Course course = new Course.CourseBuilder(parts[0], parts[1])
                         .credits(Integer.parseInt(parts[2]))
                         .department(parts[3])
                         .semester(Semester.valueOf(parts[4].toUpperCase()))
                         .build();
                     courseService.addCourse(course);
                 });
            System.out.println("Successfully imported " + courseService.getAllCourses().size() + " courses.");
        } catch (IOException e) {
            System.err.println("Error reading courses file: " + e.getMessage());
        }
    }
    
    /**
     * Exports all student data to students.csv.
     */
    public void exportStudents() {
        String header = "id,firstName,lastName,regNo,email";
        List<String> lines = studentService.getAllStudents().stream()
            .map(s -> String.join(",",
                String.valueOf(s.getId()),
                s.getName().getFirstName(),
                s.getName().getLastName(),
                s.getRegNo(),
                s.getEmail()))
            .collect(Collectors.toList());
        
        lines.add(0, header); // Add header at the beginning
        
        try {
            Files.write(studentsFilePath, lines, StandardCharsets.UTF_8);
            System.out.println("Student data exported to " + studentsFilePath);
        } catch (IOException e) {
            System.err.println("Error exporting students: " + e.getMessage());
        }
    }

    /**
     * Exports all course data to courses.csv.
     */
    public void exportCourses() {
        String header = "code,title,credits,department,semester";
         List<String> lines = courseService.getAllCourses().stream()
            .map(c -> String.join(",",
                c.getCode(),
                c.getTitle(),
                String.valueOf(c.getCredits()),
                c.getDepartment(),
                c.getSemester().name()))
            .collect(Collectors.toList());
            
        lines.add(0, header);

        try {
            Files.write(coursesFilePath, lines, StandardCharsets.UTF_8);
            System.out.println("Course data exported to " + coursesFilePath);
        } catch (IOException e) {
            System.err.println("Error exporting courses: " + e.getMessage());
        }
    }
}
