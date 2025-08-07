package com.example.Adamas.service;

import com.example.Adamas.entity.Student;
import com.example.Adamas.repository.StudentRepository;
import com.example.Adamas.dto.StudentResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public StudentResponseDto saveAllStudents(List<Student> students) {
        List<String> success = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        for (Student student : students) {
            try {
                validateStudent(student);
                repository.save(student);
                success.add(student.getStudentId());
            } catch (Exception e) {
                errors.add("StudentId " + student.getStudentId() + " failed: " + e.getMessage());
            }
        }

        return new StudentResponseDto(success, errors);
    }

    private void validateStudent(Student student) {
        if (student.getStudentId() == null || student.getStudentId().isEmpty()) {
            throw new RuntimeException("StudentId is missing");
        }
        if (student.getMarks() == null || student.getMarks() < 0) {
            throw new RuntimeException("Marks are invalid");
        }
    }
}

