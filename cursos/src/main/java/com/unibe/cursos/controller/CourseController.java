package com.unibe.cursos.controller;

import com.unibe.cursos.dto.CoursePatchRequest;
import com.unibe.cursos.dto.ProfesorDTO;
import com.unibe.cursos.entity.Course;
import com.unibe.cursos.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

	private final CourseService courseService;

	public CourseController(CourseService courseService) {
		this.courseService = courseService;
	}

	@GetMapping("/teachers")
	public List<ProfesorDTO> findAllProfesores() {
		return courseService.findAllProfesores();
	}

	@GetMapping
	public ResponseEntity<Page<Course>> list(Pageable pageable) {
		return ResponseEntity.ok(courseService.findAll(pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<Course> getById(@PathVariable("id") Long id) {
		return ResponseEntity.ok(courseService.findById(id));
	}

	@GetMapping("/search")
	public ResponseEntity<Page<Course>> search(
			@RequestParam(value = "name", required = false) String name,
			@RequestParam(value = "description", required = false) String description,
			Pageable pageable) {
		return ResponseEntity.ok(courseService.search(name, description, pageable));
	}

	@PostMapping
	public ResponseEntity<Course> create(@Valid @RequestBody Course course) {
		Course created = courseService.create(course);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Course> replace(@PathVariable("id") Long id, @Valid @RequestBody Course course) {
		return ResponseEntity.ok(courseService.replace(id, course));
	}

	@PatchMapping("/{id}")
	public ResponseEntity<Course> patch(@PathVariable("id") Long id, @Valid @RequestBody CoursePatchRequest patch) {
		return ResponseEntity.ok(courseService.patch(id, patch));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		courseService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
