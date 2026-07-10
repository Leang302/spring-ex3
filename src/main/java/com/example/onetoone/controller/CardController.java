package com.example.onetoone.controller;

import com.example.onetoone.dto.CardDto;
import com.example.onetoone.service.CardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@Tag(name = "Cards", description = "Standalone CRUD for cards (assign to a student via the Students API)")
public class CardController {

    private final CardService cardService;

    @GetMapping
    @Operation(summary = "List all cards")
    public List<CardDto> getAll() {
        return cardService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a card by id")
    public CardDto getById(@PathVariable Long id) {
        return cardService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a card")
    public ResponseEntity<CardDto> create(@Valid @RequestBody CardDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cardService.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a card")
    public CardDto update(@PathVariable Long id, @Valid @RequestBody CardDto request) {
        return cardService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a card (detaches it from its student first)")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cardService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
