package com.learnwords.service;

import com.learnwords.entity.LearningRecord;
import com.learnwords.entity.WrongWord;
import com.learnwords.repository.LearningRecordRepository;
import com.learnwords.repository.WrongWordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class LearningRecordService {

    @Autowired
    private LearningRecordRepository learningRecordRepository;

    @Autowired
    private WrongWordRepository wrongWordRepository;

    public void recordLearning(Long wordId, Boolean isKnown) {
        Optional<LearningRecord> existingRecord = learningRecordRepository.findByWordId(wordId);
        
        LearningRecord record;
        if (existingRecord.isPresent()) {
            record = existingRecord.get();
            record.setIsKnown(isKnown);
            record.setReviewCount(record.getReviewCount() + 1);
            record.setLastReviewTime(LocalDateTime.now());
        } else {
            record = new LearningRecord();
            record.setWordId(wordId);
            record.setIsKnown(isKnown);
            record.setReviewCount(1);
            record.setLastReviewTime(LocalDateTime.now());
        }
        
        learningRecordRepository.save(record);

        if (!isKnown) {
            addToWrongWords(wordId);
        } else {
            removeFromWrongWords(wordId);
        }
    }

    private void addToWrongWords(Long wordId) {
        Optional<WrongWord> existingWrong = wrongWordRepository.findByWordId(wordId);
        
        if (existingWrong.isPresent()) {
            WrongWord wrongWord = existingWrong.get();
            wrongWord.setWrongCount(wrongWord.getWrongCount() + 1);
            wrongWord.setLastWrongTime(LocalDateTime.now());
            wrongWordRepository.save(wrongWord);
        } else {
            WrongWord wrongWord = new WrongWord();
            wrongWord.setWordId(wordId);
            wrongWord.setWrongCount(1);
            wrongWord.setLastWrongTime(LocalDateTime.now());
            wrongWordRepository.save(wrongWord);
        }
    }

    private void removeFromWrongWords(Long wordId) {
        wrongWordRepository.findByWordId(wordId).ifPresent(wrongWordRepository::delete);
    }

    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("knownWords", learningRecordRepository.countKnownWords());
        stats.put("learnedWords", learningRecordRepository.countLearnedWords());
        stats.put("wrongWords", wrongWordRepository.count());
        return stats;
    }
}
