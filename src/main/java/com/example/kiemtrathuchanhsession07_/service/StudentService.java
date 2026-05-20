package com.example.kiemtrathuchanhsession07_.service;

import com.example.kiemtrathuchanhsession07_.model.entity.Student;
import java.util.List;
import java.util.Map;


public interface StudentService {
    List<Student> getAll();
    Student findById(Long id);
    Student createStudent(Student student);
    Student updateStudent(Long id, Student student);
    Student patchStudent(Long id, Map<String, Object> fields);
    void deleteStudent(Long id);
}