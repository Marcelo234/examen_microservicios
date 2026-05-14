
//El microservicio de cursos va a recibir datos del profesor, pero necesita toda la entidad de datos
//completa. Solo necesita un contenedor para recibir la respuesta

package com.unibe.cursos.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProfesorDTO {
    private Long id;
    private String name;
    private String specialty;
    private String email;
    private String phone;
}
