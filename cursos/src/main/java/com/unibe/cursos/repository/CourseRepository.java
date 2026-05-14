package com.unibe.cursos.repository;

import com.unibe.cursos.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

	@Query("""
			SELECT c FROM Course c
			WHERE (:namePattern IS NULL OR LOWER(c.name) LIKE LOWER(:namePattern))
			  AND (:descPattern IS NULL OR LOWER(c.description) LIKE LOWER(:descPattern))
			""")
	Page<Course> searchByNameOrDescription(
			@Param("namePattern") String namePattern,
			@Param("descPattern") String descPattern,
			Pageable pageable);
}
