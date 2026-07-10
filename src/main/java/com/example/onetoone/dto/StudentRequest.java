package com.example.onetoone.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Payload to create or update a student, optionally linking a card by id")
public class StudentRequest {

    @NotBlank(message = "name is required")
    @Schema(description = "Student full name", example = "Jane Doe")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "email must be a valid address")
    @Schema(description = "Student email (unique)", example = "jane.doe@example.com")
    private String email;

    @Schema(description = "Id of an existing card to attach. "
            + "Null leaves the student without a card (or detaches the current one on update).",
            example = "1")
    private Long cardId;
}
