package com.unibe.cursos.service;

import com.unibe.cursos.dto.CoursePatchRequest;
import com.unibe.cursos.dto.ProfesorDTO;
import com.unibe.cursos.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {

	List<ProfesorDTO> findAllProfesores();

	Page<Course> findAll(Pageable pageable);

	Course findById(Long id);

	Page<Course> search(String name, String description, Pageable pageable);

	Course create(Course course);

	Course replace(Long id, Course course);

	Course patch(Long id, CoursePatchRequest patch);

	void deleteById(Long id);
}
