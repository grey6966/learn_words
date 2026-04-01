package com.learnwords.service;

import com.learnwords.entity.Word;
import com.learnwords.entity.WrongWord;
import com.learnwords.repository.WordRepository;
import com.learnwords.repository.WrongWordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class WrongWordService {

    @Autowired
    private WrongWordRepository wrongWordRepository;

    @Autowired
    private WordRepository wordRepository;

    public List<WrongWord> getAllWrongWords() {
        return wrongWordRepository.findAll();
    }

    public List<Word> getWrongWordsWithDetail() {
        return wrongWordRepository.findAll().stream()
                .map(ww -> wordRepository.findById(ww.getWordId()).orElse(null))
                .filter(word -> word != null)
                .collect(Collectors.toList());
    }

    public List<WrongWord> getLatestWrongWords(Integer limit) {
        return wrongWordRepository.findLatestWrongWords(limit);
    }

    public void removeWrongWord(Long wordId) {
        wrongWordRepository.findByWordId(wordId).ifPresent(wrongWordRepository::delete);
    }
}
