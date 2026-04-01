package com.learnwords.controller;

import com.learnwords.service.LearningRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/learning")
public class LearningController {

    @Autowired
    private LearningRecordService learningRecordService;

    @PostMapping("/record")
    public ResponseEntity<Void> recordLearning(@RequestBody Map<String, Object> request) {
        Long wordId = Long.valueOf(request.get("wordId").toString());
        Boolean isKnown = Boolean.valueOf(request.get("isKnown").toString());
        learningRecordService.recordLearning(wordId, isKnown);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        return ResponseEntity.ok(learningRecordService.getStatistics());
    }
}
