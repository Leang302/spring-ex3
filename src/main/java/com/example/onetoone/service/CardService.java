package com.example.onetoone.service;

import com.example.onetoone.dto.CardDto;
import com.example.onetoone.entity.Card;
import com.example.onetoone.entity.Student;
import com.example.onetoone.exception.DuplicateResourceException;
import com.example.onetoone.exception.ResourceNotFoundException;
import com.example.onetoone.mapper.CardMapper;
import com.example.onetoone.repository.CardRepository;
import com.example.onetoone.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;
    private final StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<CardDto> findAll() {
        return cardRepository.findAll().stream()
                .map(CardMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public CardDto findById(Long id) {
        return CardMapper.toDto(getOrThrow(id));
    }

    @Transactional
    public CardDto create(CardDto request) {
        if (cardRepository.existsByCardNumber(request.getCardNumber())) {
            throw new DuplicateResourceException("Card already exists with number: " + request.getCardNumber());
        }
        Card saved = cardRepository.save(CardMapper.toEntity(request));
        return CardMapper.toDto(saved);
    }

    @Transactional
    public CardDto update(Long id, CardDto request) {
        Card card = getOrThrow(id);

        if (!card.getCardNumber().equals(request.getCardNumber())
                && cardRepository.existsByCardNumber(request.getCardNumber())) {
            throw new DuplicateResourceException("Card already exists with number: " + request.getCardNumber());
        }

        CardMapper.updateEntity(card, request);
        return CardMapper.toDto(cardRepository.save(card));
    }

    @Transactional
    public void delete(Long id) {
        Card card = getOrThrow(id);

        // Detach from its student first so the FK constraint is not violated.
        studentRepository.findByCardId(id).ifPresent(student -> {
            student.setCard(null);
            studentRepository.save(student);
        });

        cardRepository.delete(card);
    }

    private Card getOrThrow(Long id) {
        return cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id: " + id));
    }
}
