package com.flashcards.flashcardsapp.repo;


import com.flashcards.flashcardsapp.model.Deck;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeckRepository extends JpaRepository<Deck, Long> {

}
