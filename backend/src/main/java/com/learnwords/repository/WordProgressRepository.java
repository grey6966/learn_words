package com.learnwords.repository;

import com.learnwords.entity.WordProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WordProgressRepository extends JpaRepository<WordProgress, Long> {
    Optional<WordProgress> findByWordId(Long wordId);
    List<WordProgress> findByStatus(WordProgress.Status status);
    List<WordProgress> findByWrongCountGreaterThan(Integer count);
}
