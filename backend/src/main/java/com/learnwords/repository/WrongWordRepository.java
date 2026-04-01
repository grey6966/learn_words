package com.learnwords.repository;

import com.learnwords.entity.WrongWord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WrongWordRepository extends JpaRepository<WrongWord, Long> {

    Optional<WrongWord> findByWordId(Long wordId);

    @Query(value = "SELECT ww.* FROM wrong_word ww ORDER BY ww.last_wrong_time DESC LIMIT ?1", nativeQuery = true)
    List<WrongWord> findLatestWrongWords(Integer limit);
}
