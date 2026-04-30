package com.unibe.estudiantes.service;

import com.unibe.estudiantes.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {
	Page<Student> list(Pageable pageable);

	Student getById(Long id);

	Student create(Student student);
}
