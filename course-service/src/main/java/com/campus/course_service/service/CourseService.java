package com.campus.course_service.service;

import com.campus.course_service.client.StudentClient;
import com.campus.course_service.model.Course;
import com.campus.course_service.model.StudentDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CourseService {

    private final StudentClient studentClient;

    public CourseService(StudentClient studentClient) {
        this.studentClient = studentClient;
    }

    private final List<Course> courses = List.of(
            new Course(1L, "Microservices with Spring", 30),
            new Course(2L, "Cloud Computing", 40),
            new Course(3L, "Data Structures", 60)
    );

    public List<Course> getAllCourses() {
        return courses;
    }

    public Map<String, Object> enroll(Long courseId, Long studentId) {

        Course course = courses.stream()
                .filter(c -> c.id().equals(courseId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Course not found"));

        StudentDto student = studentClient.getStudent(studentId);

        return Map.of(
                "message", "Enrollment Successful",
                "course", course.title(),
                "student", student.name(),
                "email", student.email()
        );
    }
}
