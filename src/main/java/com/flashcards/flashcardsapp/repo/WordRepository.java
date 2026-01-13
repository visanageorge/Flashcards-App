package com.flashcards.flashcardsapp.repo;

import com.flashcards.flashcardsapp.model.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WordRepository extends JpaRepository<Word, Long> {
    Optional<Word> findByTerm(String term);
}
