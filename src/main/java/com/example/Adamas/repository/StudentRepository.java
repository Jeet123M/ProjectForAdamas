package com.example.Adamas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Adamas.entity.Student;

public interface StudentRepository extends JpaRepository<Student, String> {
}
