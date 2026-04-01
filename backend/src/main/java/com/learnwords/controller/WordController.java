package com.learnwords.controller;

import com.learnwords.entity.Word;
import com.learnwords.entity.WordProgress;
import com.learnwords.service.WordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/words")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class WordController {
    private final WordService wordService;

    @GetMapping
    public ResponseEntity<List<Word>> getAllWords() {
        return ResponseEntity.ok(wordService.getAllWords());
    }

    @GetMapping("/with-progress")
    public ResponseEntity<List<Map<String, Object>>> getAllWordsWithProgress() {
        return ResponseEntity.ok(wordService.getAllWordsWithProgress());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Word> getWordById(@PathVariable Long id) {
        Word word = wordService.getWordById(id);
        return word != null ? ResponseEntity.ok(word) : ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}/progress")
    public ResponseEntity<WordProgress> getProgress(@PathVariable Long id) {
        return ResponseEntity.ok(wordService.getOrCreateProgress(id));
    }

    @PostMapping("/{id}/know")
    public ResponseEntity<WordProgress> markAsKnow(@PathVariable Long id) {
        return ResponseEntity.ok(wordService.markAsKnow(id));
    }

    @PostMapping("/{id}/dont-know")
    public ResponseEntity<WordProgress> markAsDontKnow(@PathVariable Long id) {
        return ResponseEntity.ok(wordService.markAsDontKnow(id));
    }

    @GetMapping("/wrong")
    public ResponseEntity<List<WordProgress>> getWrongWords() {
        return ResponseEntity.ok(wordService.getWrongWords());
    }

    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        return ResponseEntity.ok(wordService.getStatistics());
    }

    @PostMapping
    public ResponseEntity<Word> saveWord(@RequestBody Word word) {
        return ResponseEntity.ok(wordService.saveWord(word));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWord(@PathVariable Long id) {
        wordService.deleteWord(id);
        return ResponseEntity.noContent().build();
    }
}
