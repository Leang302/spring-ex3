package com.example.onetoone.repository;

import com.example.onetoone.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

    Optional<Student> findByEmail(String email);

    /** The student currently holding the given card, if any. */
    Optional<Student> findByCardId(Long cardId);
}
