package com.example.kiemtrathuchanhsession07_.repository;

import com.example.kiemtrathuchanhsession07_.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {
}