package com.example.onetoone.service;

import com.example.onetoone.dto.StudentRequest;
import com.example.onetoone.dto.StudentResponse;
import com.example.onetoone.entity.Card;
import com.example.onetoone.entity.Student;
import com.example.onetoone.exception.DuplicateResourceException;
import com.example.onetoone.exception.ResourceNotFoundException;
import com.example.onetoone.mapper.StudentMapper;
import com.example.onetoone.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream()
                .map(StudentMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(Long id) {
        return StudentMapper.toResponse(getOrThrow(id));
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Student already exists with email: " + request.getEmail());
        }
        Student saved = studentRepository.save(StudentMapper.toEntity(request));
        return StudentMapper.toResponse(saved);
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

        // Update the associated card in place (orphanRemoval handles replacement).
        Card card = student.getCard();
        if (card == null) {
            student.setCard(StudentMapper.toCardEntity(request.getCard()));
        } else {
            card.setCardNumber(request.getCard().getCardNumber());
            card.setIssuedBy(request.getCard().getIssuedBy());
        }

        return StudentMapper.toResponse(studentRepository.save(student));
    }

    @Transactional
    public void delete(Long id) {
        Student student = getOrThrow(id);
        studentRepository.delete(student);
    }

    private Student getOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }
}
