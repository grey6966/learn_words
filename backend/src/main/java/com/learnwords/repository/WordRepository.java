package com.learnwords.repository;

import com.learnwords.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WordRepository extends JpaRepository<Word, Long> {

    @Query(value = "SELECT * FROM word ORDER BY RAND() LIMIT ?1", nativeQuery = true)
    List<Word> findRandomWords(Integer limit);

    @Query(value = "SELECT w.* FROM word w LEFT JOIN learning_record lr ON w.id = lr.word_id WHERE lr.id IS NULL ORDER BY RAND() LIMIT ?1", nativeQuery = true)
    List<Word> findUnlearnedWords(Integer limit);
}
