package com.unibe.estudiantes.repository;

import com.unibe.estudiantes.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
	boolean existsByEmailIgnoreCase(String email);
}
