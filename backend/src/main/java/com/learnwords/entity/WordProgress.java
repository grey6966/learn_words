package com.learnwords.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "word_progress")
public class WordProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "word_id", nullable = false, unique = true)
    private Long wordId;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "word_id", insertable = false, updatable = false)
    private Word word;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.UNKNOWN;

    @Column(name = "review_count")
    private Integer reviewCount = 0;

    @Column(name = "wrong_count")
    private Integer wrongCount = 0;

    @Column(name = "last_review_at")
    private LocalDateTime lastReviewAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum Status {
        UNKNOWN,
        KNOW,
        MASTERED
    }
}
