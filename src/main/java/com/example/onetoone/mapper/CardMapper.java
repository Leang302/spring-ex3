package com.example.onetoone.mapper;

import com.example.onetoone.dto.CardDto;
import com.example.onetoone.entity.Card;

/**
 * Converts between {@link Card} entities and {@link CardDto}.
 */
public final class CardMapper {

    private CardMapper() {
    }

    public static Card toEntity(CardDto dto) {
        if (dto == null) {
            return null;
        }
        return Card.builder()
                .cardNumber(dto.getCardNumber())
                .issuedBy(dto.getIssuedBy())
                .build();
    }

    public static CardDto toDto(Card card) {
        if (card == null) {
            return null;
        }
        return CardDto.builder()
                .id(card.getId())
                .cardNumber(card.getCardNumber())
                .issuedBy(card.getIssuedBy())
                .build();
    }

    /** Copies mutable fields from the DTO onto an existing entity. */
    public static void updateEntity(Card card, CardDto dto) {
        card.setCardNumber(dto.getCardNumber());
        card.setIssuedBy(dto.getIssuedBy());
    }
}
