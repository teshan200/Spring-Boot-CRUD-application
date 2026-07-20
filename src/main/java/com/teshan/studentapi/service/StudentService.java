package com.teshan.studentapi.service;

import com.teshan.studentapi.exception.StudentNotFoundException;
import com.teshan.studentapi.model.Student;
import com.teshan.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer containing all business logic for Student operations.
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /** Returns all students in the database. */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /** Returns a single student by ID, or throws 404 if not found. */
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    /** Persists a new student and returns the saved entity (with generated ID). */
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    /**
     * Updates an existing student identified by {@code id}.
     * Throws 404 if no student with that ID exists.
     */
    public Student updateStudent(Long id, Student updatedData) {
        Student existing = getStudentById(id);
        existing.setName(updatedData.getName());
        existing.setEmail(updatedData.getEmail());
        existing.setCourse(updatedData.getCourse());
        existing.setYear(updatedData.getYear());
        return studentRepository.save(existing);
    }

    /**
     * Deletes the student identified by {@code id}.
     * Throws 404 if no student with that ID exists.
     */
    public void deleteStudent(Long id) {
        Student existing = getStudentById(id);
        studentRepository.delete(existing);
    }
}
