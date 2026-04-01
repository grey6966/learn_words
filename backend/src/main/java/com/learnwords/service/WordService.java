package com.learnwords.service;

import com.learnwords.entity.Word;
import com.learnwords.entity.WordProgress;
import com.learnwords.repository.WordProgressRepository;
import com.learnwords.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WordService {
    private final WordRepository wordRepository;
    private final WordProgressRepository wordProgressRepository;

    public List<Word> getAllWords() {
        return wordRepository.findAll();
    }

    public List<Map<String, Object>> getAllWordsWithProgress() {
        List<Word> words = wordRepository.findAll();
        return words.stream().map(word -> {
            Map<String, Object> map = new HashMap<>();
            map.put("word", word);
            map.put("progress", getOrCreateProgress(word.getId()));
            return map;
        }).collect(Collectors.toList());
    }

    public Word getWordById(Long id) {
        return wordRepository.findById(id).orElse(null);
    }

    public WordProgress getOrCreateProgress(Long wordId) {
        return wordProgressRepository.findByWordId(wordId)
                .orElseGet(() -> {
                    WordProgress progress = new WordProgress();
                    progress.setWordId(wordId);
                    return wordProgressRepository.save(progress);
                });
    }

    @Transactional
    public WordProgress markAsKnow(Long wordId) {
        WordProgress progress = getOrCreateProgress(wordId);
        progress.setReviewCount(progress.getReviewCount() + 1);
        progress.setLastReviewAt(LocalDateTime.now());
        if (progress.getStatus() == WordProgress.Status.UNKNOWN) {
            progress.setStatus(WordProgress.Status.KNOW);
        } else if (progress.getStatus() == WordProgress.Status.KNOW) {
            progress.setStatus(WordProgress.Status.MASTERED);
        }
        return wordProgressRepository.save(progress);
    }

    @Transactional
    public WordProgress markAsDontKnow(Long wordId) {
        WordProgress progress = getOrCreateProgress(wordId);
        progress.setReviewCount(progress.getReviewCount() + 1);
        progress.setWrongCount(progress.getWrongCount() + 1);
        progress.setStatus(WordProgress.Status.UNKNOWN);
        progress.setLastReviewAt(LocalDateTime.now());
        return wordProgressRepository.save(progress);
    }

    public List<WordProgress> getWrongWords() {
        return wordProgressRepository.findByWrongCountGreaterThan(0);
    }

    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        List<WordProgress> allProgress = wordProgressRepository.findAll();
        long totalWords = wordRepository.count();
        long masteredWords = allProgress.stream().filter(p -> p.getStatus() == WordProgress.Status.MASTERED).count();
        long knowWords = allProgress.stream().filter(p -> p.getStatus() == WordProgress.Status.KNOW).count();
        long unknownWords = totalWords - masteredWords - knowWords;
        long totalReviews = allProgress.stream().mapToInt(WordProgress::getReviewCount).sum();
        long totalWrongs = allProgress.stream().mapToInt(WordProgress::getWrongCount).sum();

        stats.put("totalWords", totalWords);
        stats.put("masteredWords", masteredWords);
        stats.put("knowWords", knowWords);
        stats.put("unknownWords", unknownWords);
        stats.put("totalReviews", totalReviews);
        stats.put("totalWrongs", totalWrongs);
        stats.put("masteredRate", totalWords > 0 ? (double) masteredWords / totalWords * 100 : 0);

        return stats;
    }

    @Transactional
    public Word saveWord(Word word) {
        return wordRepository.save(word);
    }

    @Transactional
    public void deleteWord(Long id) {
        wordRepository.deleteById(id);
    }
}
