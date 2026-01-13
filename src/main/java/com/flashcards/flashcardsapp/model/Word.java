package com.flashcards.flashcardsapp.model;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name="words")
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "term", length = 100, nullable = false, unique = true)
    private String term;

    @Column(name = "definition", columnDefinition = "text", nullable = false)
    private String definition;

    @Column(name = "source", length = 50, nullable = false)
    private String source;

    @Column(name = "fetched_at", nullable = false)
    private OffsetDateTime fetchedAt;

    @PrePersist
    void prePersist(){
        fetchedAt = OffsetDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTerm() {
        return term;
    }
    public void setTerm(String term) {
        this.term = term;
    }

    public String getDefinition() {
        return definition;
    }
    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getSource() {
        return source;
    }
    public void setSource(String source) {
        this.source = source;
    }

    public OffsetDateTime getFetchedAt() {
        return fetchedAt;
    }
    public void setFetchedAt(OffsetDateTime fetchedAt) {
        this.fetchedAt = fetchedAt;
    }
}
