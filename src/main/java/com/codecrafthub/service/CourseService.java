
package com.codecrafthub.service;

import com.codecrafthub.model.Course;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class CourseService {

    private final ObjectMapper objectMapper;
    private final File file = new File("courses.json");

    private static final Set<String> VALID_STATUSES = Set.of(
            "Not Started", "In Progress", "Completed"
    );

    public CourseService(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
	}

    // Load courses from the JSON file.
    private List<Course> loadCourses() {
        try {
            if (!file.exists()) {
                saveCourses(new ArrayList<>());
                return new ArrayList<>();
            }

            return objectMapper.readValue(
                    file,
                    new TypeReference<List<Course>>() {}
            );

        } catch (IOException e) {
            throw new RuntimeException("Error reading courses.json", e);
        }
    }

    // Save courses to the JSON file.
    private void saveCourses(List<Course> courses) {
        try {
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, courses);

        } catch (IOException e) {
            throw new RuntimeException("Error writing courses.json", e);
        }
    }

    // Validate required fields and status.
    private void validateCourse(Course course) {
        if (course.getName() == null || course.getName().isBlank()) {
            throw new IllegalArgumentException("Course name is required");
        }

        if (course.getDescription() == null
                || course.getDescription().isBlank()) {
            throw new IllegalArgumentException("Course description is required");
        }

        if (course.getTargetDate() == null) {
            throw new IllegalArgumentException("Target date is required");
        }

        if (course.getStatus() == null
                || !VALID_STATUSES.contains(course.getStatus())) {
            throw new IllegalArgumentException(
                    "Status must be Not Started, In Progress, or Completed"
            );
        }
    }

    public List<Course> getAllCourses() {
        return loadCourses();
    }

    public Optional<Course> getCourseById(Long id) {
        return loadCourses().stream()
                .filter(course -> course.getId().equals(id))
                .findFirst();
    }

    public Course createCourse(Course course) {
        validateCourse(course);

        List<Course> courses = loadCourses();

        long nextId = courses.stream()
                .mapToLong(Course::getId)
                .max()
                .orElse(0) + 1;

        course.setId(nextId);
        course.setCreatedAt(LocalDateTime.now());

        courses.add(course);
        saveCourses(courses);

        return course;
    }

    public Optional<Course> updateCourse(Long id, Course updatedCourse) {
        validateCourse(updatedCourse);

        List<Course> courses = loadCourses();

        Optional<Course> existing = courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst();

        if (existing.isEmpty()) {
            return Optional.empty();
        }

        // Preserve the original creation timestamp.
        updatedCourse.setId(id);
        updatedCourse.setCreatedAt(existing.get().getCreatedAt());

        courses.replaceAll(course ->
                course.getId().equals(id) ? updatedCourse : course
        );

        saveCourses(courses);

        return Optional.of(updatedCourse);
    }

    public boolean deleteCourse(Long id) {
        List<Course> courses = loadCourses();

        boolean removed = courses.removeIf(
                course -> course.getId().equals(id)
        );

        if (removed) {
            saveCourses(courses);
        }

        return removed;
    }

}
