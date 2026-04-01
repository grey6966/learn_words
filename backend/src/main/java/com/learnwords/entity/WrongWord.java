package com.learnwords.entity;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "wrong_word")
@EntityListeners(AuditingEntityListener.class)
public class WrongWord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "word_id", nullable = false, unique = true)
    private Long wordId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "word_id", insertable = false, updatable = false)
    private Word word;

    @Column(name = "wrong_count")
    private Integer wrongCount = 1;

    @CreatedDate
    @Column(name = "added_time", updatable = false)
    private LocalDateTime addedTime;

    @Column(name = "last_wrong_time")
    private LocalDateTime lastWrongTime;
}
