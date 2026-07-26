package com.example.backendd.controller;

import org.springframework.web.bind.annotation.*;
import com.example.backendd.dto.StudentDTO;
import com.example.backendd.services.StudentService;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping("/student")
    public String createStudent(@RequestBody StudentDTO dto) {

        service.saveStudent(dto);

        return "Student Saved Successfully";
    }
}