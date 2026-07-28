package com.campus.course_service.client;

import com.campus.course_service.model.StudentDto;
import org.springframework.stereotype.Component;

@Component
public class StudentClientFallback implements StudentClient {

    @Override
    public StudentDto getStudent(Long id) {

        return new StudentDto(
                id,
                "Unknown (student-service is down)",
                "n/a"
        );

    }
}
