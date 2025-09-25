package edu.ccrm.service;

import edu.ccrm.domain.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Manages the business logic for students.
 * This includes adding and finding students.
 */
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        // In a real application, you would check for duplicates
        students.add(student);
    }

    public Student findStudentByRegNo(String regNo) {
        // Using an Optional for cleaner handling of nulls
        return students.stream()
                .filter(s -> s.getRegNo().equalsIgnoreCase(regNo))
                .findFirst()
                .orElse(null);
    }
    
    public List<Student> getAllStudents() {
        return new ArrayList<>(students); // Return a copy for encapsulation
    }

    public void listAllStudents() {
        System.out.println("\n--- All Students ---");
        students.forEach(System.out::println);
    }
}
