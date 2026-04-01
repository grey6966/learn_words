package com.learnwords.controller;

import com.learnwords.common.Result;
import com.learnwords.dto.WordStudyDTO;
import com.learnwords.entity.Word;
import com.learnwords.service.WordService;
import com.learnwords.vo.ProgressVO;
import com.learnwords.vo.WordDetailVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/words")
public class WordController {

    @Autowired
    private WordService wordService;

    @GetMapping("/study")
    public Result<List<WordDetailVO>> getStudyWords(
            @RequestParam(required = false, defaultValue = "default") String userId,
            @RequestParam(required = false, defaultValue = "10") Integer limit) {
        return Result.success(wordService.getStudyWords(userId, limit));
    }

    @GetMapping("/error")
    public Result<List<WordDetailVO>> getErrorWords(
            @RequestParam(required = false, defaultValue = "default") String userId,
            @RequestParam(required = false, defaultValue = "10") Integer limit) {
        return Result.success(wordService.getErrorWords(userId, limit));
    }

    @PostMapping("/study")
    public Result<Void> submitStudyResult(@RequestBody WordStudyDTO dto) {
        wordService.submitStudyResult(dto);
        return Result.success();
    }

    @GetMapping("/progress")
    public Result<ProgressVO> getProgress(
            @RequestParam(required = false, defaultValue = "default") String userId) {
        return Result.success(wordService.getProgress(userId));
    }

    @GetMapping("/list")
    public Result<List<Word>> getAllWords() {
        return Result.success(wordService.getAllWords());
    }
}
