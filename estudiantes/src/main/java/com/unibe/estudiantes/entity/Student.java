package com.unibe.estudiantes.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 2, max = 60, message = "El nombre debe tener entre 2 y 60 caracteres")
	@Column(nullable = false, length = 60)
	private String firstName;

	@NotBlank(message = "El apellido es obligatorio")
	@Size(min = 2, max = 60, message = "El apellido debe tener entre 2 y 60 caracteres")
	@Column(nullable = false, length = 60)
	private String lastName;

	@NotBlank(message = "El email es obligatorio")
	@Email(message = "El email no tiene un formato válido")
	@Size(max = 120, message = "El email no puede superar 120 caracteres")
	@Column(nullable = false, unique = true, length = 120)
	private String email;
}
