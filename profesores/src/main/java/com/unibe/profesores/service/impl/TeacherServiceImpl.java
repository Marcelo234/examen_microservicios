package com.unibe.profesores.service.impl;

import com.unibe.profesores.entity.Teacher;
import com.unibe.profesores.repository.TeacherRepository;
import com.unibe.profesores.service.TeacherService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public Teacher saveTeacher(Teacher teacher) {
        Optional<Teacher> existing = teacherRepository.findByEmail(teacher.getEmail());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Ya existe un profesor con este email");
        }
        return teacherRepository.save(teacher);
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    @Override
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}
