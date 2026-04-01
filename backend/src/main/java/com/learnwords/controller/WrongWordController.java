package com.learnwords.controller;

import com.learnwords.entity.Word;
import com.learnwords.entity.WrongWord;
import com.learnwords.service.WrongWordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wrong-words")
public class WrongWordController {

    @Autowired
    private WrongWordService wrongWordService;

    @GetMapping
    public ResponseEntity<List<WrongWord>> getAllWrongWords() {
        return ResponseEntity.ok(wrongWordService.getAllWrongWords());
    }

    @GetMapping("/detail")
    public ResponseEntity<List<Word>> getWrongWordsWithDetail() {
        return ResponseEntity.ok(wrongWordService.getWrongWordsWithDetail());
    }

    @DeleteMapping("/{wordId}")
    public ResponseEntity<Void> removeWrongWord(@PathVariable Long wordId) {
        wrongWordService.removeWrongWord(wordId);
        return ResponseEntity.ok().build();
    }
}
