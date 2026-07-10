package com.example.onetoone.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Payload to create or update a student together with a card")
public class StudentRequest {

    @NotBlank(message = "name is required")
    @Schema(description = "Student full name", example = "Jane Doe")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "email must be a valid address")
    @Schema(description = "Student email (unique)", example = "jane.doe@example.com")
    private String email;

    @NotNull(message = "card is required")
    @Valid
    @Schema(description = "The card to associate with this student")
    private CardDto card;
}
