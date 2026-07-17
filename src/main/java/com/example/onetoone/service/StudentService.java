package com.example.onetoone.service;

import com.example.onetoone.dto.StudentRequest;
import com.example.onetoone.dto.StudentResponse;
import com.example.onetoone.entity.Card;
import com.example.onetoone.entity.Student;
import com.example.onetoone.exception.DuplicateResourceException;
import com.example.onetoone.exception.ResourceNotFoundException;
import com.example.onetoone.repository.CardRepository;
import com.example.onetoone.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CardRepository cardRepository;
    private final ModelMapper modelMapper;

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream()
                .map(student -> modelMapper.map(student, StudentResponse.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(Long id) {
        return modelMapper.map(getOrThrow(id), StudentResponse.class);
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Student already exists with email: " + request.getEmail());
        }
        Student student = modelMapper.map(request, Student.class);
        applyCard(student, request.getCardId());
        return modelMapper.map(studentRepository.save(student), StudentResponse.class);
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = getOrThrow(id);

        if (!student.getEmail().equals(request.getEmail())
                && studentRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Student already exists with email: " + request.getEmail());
        }

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        applyCard(student, request.getCardId());

        return modelMapper.map(studentRepository.save(student), StudentResponse.class);
    }

    @Transactional
    public void delete(Long id) {
        Student student = getOrThrow(id);
        studentRepository.delete(student);
    }

    /**
     * Links the given card id onto the student. A null id detaches any current card;
     * otherwise the card must exist and not already be held by a different student.
     */
    private void applyCard(Student student, Long cardId) {
        if (cardId == null) {
            student.setCard(null);
            return;
        }
        Card card = cardRepository.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id: " + cardId));

        studentRepository.findByCardId(cardId).ifPresent(holder -> {
            if (!holder.getId().equals(student.getId())) {
                throw new DuplicateResourceException(
                        "Card " + cardId + " is already assigned to student " + holder.getId());
            }
        });

        student.setCard(card);
    }

    private Student getOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }
}
