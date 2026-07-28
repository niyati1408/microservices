package com.campus.student_service.service;


import com.campus.student_service.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = List.of(
            new Student(1L, "Aarav Shah", "aarav@campus.edu"),
            new Student(2L, "Priya Nair", "priya@campus.edu"),
            new Student(3L, "Rahul Verma", "rahul@campus.edu")
    );

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Student Not Found"));
    }
}
