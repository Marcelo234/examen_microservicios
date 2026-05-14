package com.unibe.cursos.dto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "PROFESORES") //Nombre del servicio que me quiero conectar
public interface ProfesorFeignApi {
    //Obtener todos los profesores
    @GetMapping("/teachers")
    List<ProfesorDTO> obtenerProfesores();

    //Obtener un profesor
    @GetMapping("/teachers/{id}")
    ProfesorDTO obtenerProfesorPorId(@PathVariable("id") Long id);
}
