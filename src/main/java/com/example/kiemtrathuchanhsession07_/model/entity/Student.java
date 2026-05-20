package com.example.kiemtrathuchanhsession07_.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Students")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@Builder

public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long id;

    @Column(name = "student_fullName")
    private String fullName;

    @Column(name = "student_email")
    private String email;

    @Column(name = "gpa")
    private Double gpa;
}

