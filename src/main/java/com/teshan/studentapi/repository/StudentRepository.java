package com.teshan.studentapi.repository;

import com.teshan.studentapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for Student entities.
 * All CRUD operations are auto-implemented by Spring Data.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
