package com.campus.course_service.controller;

import com.campus.course_service.model.Course;
import com.campus.course_service.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> allCourses() {
        return courseService.getAllCourses();
    }

    @PostMapping("/{courseId}/enroll/{studentId}")
    public Map<String, Object> enroll(
            @PathVariable Long courseId,
            @PathVariable Long studentId) {

        return courseService.enroll(courseId, studentId);
    }
}
