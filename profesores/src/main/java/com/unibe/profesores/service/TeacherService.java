package com.unibe.profesores.service;

import com.unibe.profesores.entity.Teacher;

import java.util.List;
import java.util.Optional;

public interface TeacherService {
    Teacher saveTeacher(Teacher teacher);
    List<Teacher> getAllTeachers();
    Optional<Teacher> getTeacherById(Long id);
    void deleteTeacher(Long id);
}
