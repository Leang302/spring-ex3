package com.example.onetoone.mapper;

import com.example.onetoone.dto.CardDto;
import com.example.onetoone.dto.StudentRequest;
import com.example.onetoone.dto.StudentResponse;
import com.example.onetoone.entity.Card;
import com.example.onetoone.entity.Student;

/**
 * Converts between entities and DTOs. Kept as static helpers to avoid
 * exposing JPA entities directly through the REST layer.
 */
public final class StudentMapper {

    private StudentMapper() {
    }

    public static Card toCardEntity(CardDto dto) {
        if (dto == null) {
            return null;
        }
        return Card.builder()
                .cardNumber(dto.getCardNumber())
                .issuedBy(dto.getIssuedBy())
                .build();
    }

    public static CardDto toCardDto(Card card) {
        if (card == null) {
            return null;
        }
        return CardDto.builder()
                .id(card.getId())
                .cardNumber(card.getCardNumber())
                .issuedBy(card.getIssuedBy())
                .build();
    }

    public static Student toEntity(StudentRequest request) {
        return Student.builder()
                .name(request.getName())
                .email(request.getEmail())
                .card(toCardEntity(request.getCard()))
                .build();
    }

    public static StudentResponse toResponse(Student student) {
        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .card(toCardDto(student.getCard()))
                .build();
    }
}
