package com.campus.course_service.client;

import com.campus.course_service.model.StudentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "student-service",
        fallback = StudentClientFallback.class
)
public interface StudentClient {

    @GetMapping("/students/{id}")
    StudentDto getStudent(@PathVariable("id") Long id);

}
