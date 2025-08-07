package com.example.Adamas.controller;

import com.example.Adamas.dto.StudentResponseDto;
import com.example.Adamas.entity.Student;
import com.example.Adamas.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping("/bulk")
    public StudentResponseDto saveStudents(@RequestBody List<Student> students) {
        return service.saveAllStudents(students);
    }
}
