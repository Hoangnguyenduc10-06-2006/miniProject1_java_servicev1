package com.example.kiemtrathuchanhsession07_.controller;

import com.example.kiemtrathuchanhsession07_.model.dto.response.ApiDataResponse;
import com.example.kiemtrathuchanhsession07_.model.entity.Student;
import com.example.kiemtrathuchanhsession07_.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")

public class StudentController {

@Autowired
private StudentService studentService;


    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Student>>> getAllStudents() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sinh viên thành công",
                studentService.getAll(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> getStudentById(
            @PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy thông tin sinh viên thành công",
                studentService.findById(id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Student>> createStudent(
            @RequestBody Student student) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm sinh viên thành công",
                studentService.createStudent(student),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật sinh viên thành công",
                studentService.updateStudent(id, student),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Student>> patchStudent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> fields) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật sinh viên thành công",
                studentService.patchStudent(id, fields),
                HttpStatus.OK
        ), HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}