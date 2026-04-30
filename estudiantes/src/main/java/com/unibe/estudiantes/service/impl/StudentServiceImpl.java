package com.unibe.estudiantes.service.impl;

import com.unibe.estudiantes.entity.Student;
import com.unibe.estudiantes.repository.StudentRepository;
import com.unibe.estudiantes.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;

	public StudentServiceImpl(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	@Override
	public Page<Student> list(Pageable pageable) {
		return studentRepository.findAll(pageable);
	}

	@Override
	public Student getById(Long id) {
		return studentRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Estudiante no encontrado con id: " + id));
	}

	@Override
	@Transactional
	public Student create(Student student) {
		student.setId(null);

		String email = student.getEmail() != null ? student.getEmail().trim() : null;
		student.setEmail(email);

		if (email != null && studentRepository.existsByEmailIgnoreCase(email)) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ya existe un estudiante con ese email.");
		}

		student.setFirstName(student.getFirstName() != null ? student.getFirstName().trim() : null);
		student.setLastName(student.getLastName() != null ? student.getLastName().trim() : null);

		return studentRepository.save(student);
	}
}
