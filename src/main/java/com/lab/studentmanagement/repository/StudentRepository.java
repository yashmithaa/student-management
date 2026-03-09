package com.lab.studentmanagement.repository;

import com.lab.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Check if a student with the given email already exists
    boolean existsByEmail(String email);

    // Find students by course name (case-insensitive)
    List<Student> findByCourseIgnoreCase(String course);

    // Find a student by email
    Optional<Student> findByEmail(String email);
}
