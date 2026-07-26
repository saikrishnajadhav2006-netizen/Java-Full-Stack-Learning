package com.example.backendd.services;

import com.example.backendd.dto.StudentDTO;
import com.example.backendd.entity.Student;
import com.example.backendd.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void saveStudent(StudentDTO dto) {

        Student student = new Student();

        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setCourse(dto.getCourse());

        repository.save(student);
    }
}