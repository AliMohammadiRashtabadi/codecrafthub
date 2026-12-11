
package com.codecrafthub.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import com.codecrafthub.model.Course;
import com.codecrafthub.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Create a new course.
    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody Course course) {
        try {
            Course created = courseService.createCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return errorResponse(HttpStatus.BAD_REQUEST, e.getMessage());
        } catch (RuntimeException e) {
            return errorResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to save course"
            );
        }
    }

    // Retrieve all courses.
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // Retrieve one course by ID.
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> errorResponse(
                        HttpStatus.NOT_FOUND, "Course not found"
                ));
    }

    // Update an existing course.
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        try {
            return courseService.updateCourse(id, course)
                    .<ResponseEntity<?>>map(ResponseEntity::ok)
                    .orElseGet(() -> errorResponse(
                            HttpStatus.NOT_FOUND, "Course not found"
                    ));
        } catch (IllegalArgumentException e) {
            return errorResponse(HttpStatus.BAD_REQUEST, e.getMessage());
        } catch (RuntimeException e) {
            return errorResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to update course"
            );
        }
    }

    // Delete a course by ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        try {
            if (courseService.deleteCourse(id)) {
                return ResponseEntity.noContent().build();
            }

            return errorResponse(HttpStatus.NOT_FOUND, "Course not found");

        } catch (RuntimeException e) {
            return errorResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to delete course"
            );
        }
    }

    // Return course statistics.
    @GetMapping("/stats")
    public Map<String, Object> getCourseStats() {
        List<Course> courses = courseService.getAllCourses();

        Map<String, Long> statusCounts = new LinkedHashMap<>();

        statusCounts.put("Not Started", courses.stream()
                .filter(c -> "Not Started".equals(c.getStatus())).count());

        statusCounts.put("In Progress", courses.stream()
                .filter(c -> "In Progress".equals(c.getStatus())).count());

        statusCounts.put("Completed", courses.stream()
                .filter(c -> "Completed".equals(c.getStatus())).count());

        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalCourses", courses.size());
        stats.put("coursesByStatus", statusCounts);

        return stats;
    }

    // Create a consistent JSON error response.
    private ResponseEntity<Map<String, String>> errorResponse(
            HttpStatus status, String message) {

        Map<String, String> error = new LinkedHashMap<>();
        error.put("error", message);

        return ResponseEntity.status(status).body(error);
    }
}
