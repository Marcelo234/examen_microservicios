package com.unibe.estudiantes.controller;

import com.unibe.estudiantes.entity.Student;
import com.unibe.estudiantes.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping
	public ResponseEntity<Page<Student>> list(Pageable pageable) {
		return ResponseEntity.ok(studentService.list(pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<Student> getById(@PathVariable("id") Long id) {
		return ResponseEntity.ok(studentService.getById(id));
	}

	@PostMapping
	public ResponseEntity<Student> create(@Valid @RequestBody Student student) {
		Student created = studentService.create(student);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}
}
