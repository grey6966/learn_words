package com.learnwords.repository;

import com.learnwords.entity.LearningRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LearningRecordRepository extends JpaRepository<LearningRecord, Long> {

    Optional<LearningRecord> findByWordId(Long wordId);

    @Query(value = "SELECT COUNT(*) FROM learning_record WHERE is_known = 1", nativeQuery = true)
    Long countKnownWords();

    @Query(value = "SELECT COUNT(*) FROM learning_record", nativeQuery = true)
    Long countLearnedWords();
}
