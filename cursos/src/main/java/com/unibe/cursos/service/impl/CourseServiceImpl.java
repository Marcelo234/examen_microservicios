package com.unibe.cursos.service.impl;

import com.unibe.cursos.dto.CoursePatchRequest;
import com.unibe.cursos.dto.ProfesorDTO;
import com.unibe.cursos.dto.ProfesorFeignApi;
import com.unibe.cursos.entity.Course;
import com.unibe.cursos.exception.ResourceNotFoundException;
import com.unibe.cursos.repository.CourseRepository;
import com.unibe.cursos.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

	private final CourseRepository courseRepository;
	private final ProfesorFeignApi profesorFeignApi;

	public CourseServiceImpl(CourseRepository courseRepository, ProfesorFeignApi profesorFeignApi) {
		this.courseRepository = courseRepository;
		this.profesorFeignApi = profesorFeignApi;
	}

	@Override
	public Page<Course> findAll(Pageable pageable) {
		return courseRepository.findAll(pageable);
	}

	@Override
	public Course findById(Long id) {
		return courseRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con id: " + id));
	}

	//Obtener todos los profesores
	@Override
	public List<ProfesorDTO> findAllProfesores() {
		return profesorFeignApi.obtenerProfesores();
	}

	@Override
	public Page<Course> search(String name, String description, Pageable pageable) {
		boolean hasName = name != null && !name.isBlank();
		boolean hasDescription = description != null && !description.isBlank();
		if (!hasName && !hasDescription) {
			throw new IllegalArgumentException("Indique al menos el parámetro de consulta 'name' o 'description'.");
		}
		String namePattern = hasName ? "%" + name.trim() + "%" : null;
		String descPattern = hasDescription ? "%" + description.trim() + "%" : null;
		return courseRepository.searchByNameOrDescription(namePattern, descPattern, pageable);
	}

	@Override
	@Transactional
	public Course create(Course course) {
		course.setId(null);
		return courseRepository.save(course);
	}

	@Override
	@Transactional
	public Course replace(Long id, Course course) {
		if (!courseRepository.existsById(id)) {
			throw new ResourceNotFoundException("Curso no encontrado con id: " + id);
		}
		course.setId(id);
		return courseRepository.save(course);
	}

	@Override
	@Transactional
	public Course patch(Long id, CoursePatchRequest patch) {
		Course course = findById(id);
		boolean any = false;
		if (patch.getName() != null) {
			if (patch.getName().isBlank()) {
				throw new IllegalArgumentException("El nombre no puede estar vacío.");
			}
			course.setName(patch.getName().trim());
			any = true;
		}
		if (patch.getDescription() != null) {
			if (patch.getDescription().isBlank()) {
				throw new IllegalArgumentException("La descripción no puede estar vacía.");
			}
			course.setDescription(patch.getDescription().trim());
			any = true;
		}
		if (patch.getCredits() != null) {
			course.setCredits(patch.getCredits());
			any = true;
		}
		if (!any) {
			throw new IllegalArgumentException("Envíe al menos un campo a actualizar.");
		}
		return courseRepository.save(course);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		if (!courseRepository.existsById(id)) {
			throw new ResourceNotFoundException("Curso no encontrado con id: " + id);
		}
		courseRepository.deleteById(id);
	}
}
