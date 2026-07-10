package com.example.onetoone.mapper;

import com.example.onetoone.dto.StudentRequest;
import com.example.onetoone.dto.StudentResponse;
import com.example.onetoone.entity.Student;

/**
 * Converts between {@link Student} entities and DTOs. Kept as static helpers to
 * avoid exposing JPA entities directly through the REST layer.
 */
public final class StudentMapper {

    private StudentMapper() {
    }

    public static Student toEntity(StudentRequest request) {
        return Student.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();
    }

    public static StudentResponse toResponse(Student student) {
        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .card(CardMapper.toDto(student.getCard()))
                .build();
    }
}
