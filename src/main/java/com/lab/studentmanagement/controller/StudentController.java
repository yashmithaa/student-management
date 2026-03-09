package com.lab.studentmanagement.controller;

import com.lab.studentmanagement.model.Student;
import com.lab.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller – exposes /api/students endpoints for programmatic access.
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * POST /api/students
     * Creates a new student record.
     * Returns 201 CREATED on success, 409 CONFLICT on duplicate email,
     * or 400 BAD REQUEST on validation failure.
     */
    @PostMapping
    public ResponseEntity<?> createStudent(@Valid @RequestBody Student student) {
        try {
            Student saved = studentService.addStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    /**
     * GET /api/students
     * Returns a list of all student records.
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    /**
     * GET /api/students/{id}
     * Returns a single student by ID, or 404 if not found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student with id " + id + " not found."));
    }

    /**
     * GET /api/students?course={course}
     * Returns students enrolled in the given course.
     */
    @GetMapping(params = "course")
    public ResponseEntity<List<Student>> getStudentsByCourse(@RequestParam String course) {
        return ResponseEntity.ok(studentService.getStudentsByCourse(course));
    }
}
