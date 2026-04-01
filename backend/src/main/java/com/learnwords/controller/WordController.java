package com.learnwords.controller;

import com.learnwords.entity.Word;
import com.learnwords.service.WordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/words")
public class WordController {

    @Autowired
    private WordService wordService;

    @GetMapping
    public ResponseEntity<List<Word>> getAllWords() {
        return ResponseEntity.ok(wordService.getAllWords());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Word> getWordById(@PathVariable Long id) {
        return wordService.getWordById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/random")
    public ResponseEntity<List<Word>> getRandomWords(@RequestParam(defaultValue = "10") Integer limit) {
        return ResponseEntity.ok(wordService.getRandomWords(limit));
    }

    @GetMapping("/unlearned")
    public ResponseEntity<List<Word>> getUnlearnedWords(@RequestParam(defaultValue = "10") Integer limit) {
        return ResponseEntity.ok(wordService.getUnlearnedWords(limit));
    }

    @PostMapping
    public ResponseEntity<Word> createWord(@RequestBody Word word) {
        return ResponseEntity.ok(wordService.saveWord(word));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWord(@PathVariable Long id) {
        wordService.deleteWord(id);
        return ResponseEntity.ok().build();
    }
}
