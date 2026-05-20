package com.example.kiemtrathuchanhsession07_.service.impl;

import com.example.kiemtrathuchanhsession07_.model.entity.Student;
import com.example.kiemtrathuchanhsession07_.repository.StudentRepository;
import com.example.kiemtrathuchanhsession07_.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Không tìm thấy sinh viên với id: " + id));
    }

    @Override
    public Student createStudent(Student student) {
        if (student.getId() != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Không được truyền id khi tạo mới");
        }
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student student) {

        studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Không tìm thấy sinh viên với id: " + id));
        student.setId(id);
        return studentRepository.save(student);
    }

    @Override
    public Student patchStudent(Long id, Map<String, Object> fields) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Không tìm thấy sinh viên với id: " + id));

        if (fields.containsKey("fullName")) {
            existing.setFullName((String) fields.get("fullName"));
        }
        if (fields.containsKey("email")) {
            existing.setEmail((String) fields.get("email"));
        }
        if (fields.containsKey("gpa")) {
            existing.setGpa(((Number) fields.get("gpa")).doubleValue());
        }
        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Không tìm thấy sinh viên với id: " + id));
        studentRepository.deleteById(id);
    }
}
