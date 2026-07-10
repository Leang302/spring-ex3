package com.example.onetoone.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Card details attached to a student")
public class CardDto {

    @Schema(description = "Card id (ignored on create)", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "cardNumber is required")
    @Size(min = 4, max = 32, message = "cardNumber must be between 4 and 32 characters")
    @Schema(description = "Unique card number", example = "CARD-1001")
    private String cardNumber;

    @Schema(description = "Issuing authority", example = "University Registrar")
    private String issuedBy;
}
