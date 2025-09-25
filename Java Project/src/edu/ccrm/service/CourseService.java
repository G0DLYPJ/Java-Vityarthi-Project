package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manages the business logic for courses.
 * This includes adding, finding, and filtering courses.
 */
public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        // In a real app, check for duplicates
        courses.add(course);
    }

    public Course findCourseByCode(String courseCode) {
        return courses.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(courseCode))
                .findFirst()
                .orElse(null);
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses); // Return a copy
    }
    
    public void listAllCourses() {
        System.out.println("\n--- All Courses ---");
        courses.forEach(System.out::println);
    }

    /**
     * Filters courses by department using the Stream API.
     * @param department The department to filter by.
     * @return A list of courses matching the department.
     */
    public List<Course> filterByDepartment(String department) {
        return courses.stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    /**
     * Sorts courses by title using a lambda expression for the comparator.
     * @return A list of courses sorted by title.
     */
    public List<Course> sortByTitle() {
        return courses.stream()
                .sorted(Comparator.comparing(Course::getTitle))
                .collect(Collectors.toList());
    }
}
