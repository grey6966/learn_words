package com.learnwords.service;

import com.learnwords.entity.Word;
import com.learnwords.repository.WordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class WordService {

    @Autowired
    private WordRepository wordRepository;

    public List<Word> getAllWords() {
        return wordRepository.findAll();
    }

    public Optional<Word> getWordById(Long id) {
        return wordRepository.findById(id);
    }

    public List<Word> getRandomWords(Integer limit) {
        return wordRepository.findRandomWords(limit);
    }

    public List<Word> getUnlearnedWords(Integer limit) {
        return wordRepository.findUnlearnedWords(limit);
    }

    public Word saveWord(Word word) {
        return wordRepository.save(word);
    }

    public void deleteWord(Long id) {
        wordRepository.deleteById(id);
    }
}
