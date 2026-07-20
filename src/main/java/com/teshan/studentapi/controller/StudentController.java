package com.teshan.studentapi.controller;

import com.teshan.studentapi.model.Student;
import com.teshan.studentapi.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller exposing CRUD endpoints for Student resources.
 * Base path: /api/students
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
     * Returns 201 Created with the saved student body.
     */
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student created = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * GET /api/students
     * Retrieves all student records.
     * Returns 200 OK with the list.
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    /**
     * GET /api/students/{id}
     * Retrieves a single student by identifier.
     * Returns 200 OK, or 404 Not Found if the ID does not exist.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    /**
     * PUT /api/students/{id}
     * Updates an existing student record.
     * Returns 200 OK with the updated student, or 404 if not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody Student updatedData) {
        return ResponseEntity.ok(studentService.updateStudent(id, updatedData));
    }

    /**
     * DELETE /api/students/{id}
     * Deletes a student by identifier.
     * Returns 204 No Content on success, or 404 if not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
