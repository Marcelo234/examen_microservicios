package com.unibe.cursos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class CoursePatchRequest {

	@Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
	private String name;

	@Size(max = 500, message = "La descripción no puede superar 500 caracteres")
	private String description;

	@Min(value = 1, message = "El curso debe tener al menos 1 crédito")
	private Integer credits;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getCredits() {
		return credits;
	}

	public void setCredits(Integer credits) {
		this.credits = credits;
	}
}
