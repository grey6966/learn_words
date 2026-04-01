package com.learnwords.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.learnwords.dto.WordStudyDTO;
import com.learnwords.entity.ErrorWord;
import com.learnwords.entity.StudyRecord;
import com.learnwords.entity.Word;
import com.learnwords.mapper.ErrorWordMapper;
import com.learnwords.mapper.StudyRecordMapper;
import com.learnwords.mapper.WordMapper;
import com.learnwords.vo.ProgressVO;
import com.learnwords.vo.WordDetailVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class WordService extends ServiceImpl<WordMapper, Word> {

    @Autowired
    private WordMapper wordMapper;

    @Autowired
    private StudyRecordMapper studyRecordMapper;

    @Autowired
    private ErrorWordMapper errorWordMapper;

    public List<WordDetailVO> getStudyWords(String userId, Integer limit) {
        return wordMapper.selectRandomWords(userId, limit);
    }

    public List<WordDetailVO> getErrorWords(String userId, Integer limit) {
        return wordMapper.selectErrorWords(userId, limit);
    }

    @Transactional
    public void submitStudyResult(WordStudyDTO dto) {
        String userId = dto.getUserId() == null ? "default" : dto.getUserId();
        
        LambdaQueryWrapper<StudyRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StudyRecord::getWordId, dto.getWordId())
               .eq(StudyRecord::getUserId, userId);
        StudyRecord record = studyRecordMapper.selectOne(wrapper);

        if (record == null) {
            record = new StudyRecord();
            record.setWordId(dto.getWordId());
            record.setUserId(userId);
            record.setStudyCount(1);
            record.setCorrectCount(dto.getKnown() ? 1 : 0);
            record.setStatus(dto.getKnown() ? 1 : 2);
            record.setLastStudyTime(LocalDateTime.now());
            studyRecordMapper.insert(record);
        } else {
            record.setStudyCount(record.getStudyCount() + 1);
            if (dto.getKnown()) {
                record.setCorrectCount(record.getCorrectCount() + 1);
                record.setStatus(1);
            } else {
                record.setStatus(2);
            }
            record.setLastStudyTime(LocalDateTime.now());
            studyRecordMapper.updateById(record);
        }

        LambdaQueryWrapper<ErrorWord> errorWrapper = new LambdaQueryWrapper<>();
        errorWrapper.eq(ErrorWord::getWordId, dto.getWordId())
                    .eq(ErrorWord::getUserId, userId);
        ErrorWord errorWord = errorWordMapper.selectOne(errorWrapper);

        if (!dto.getKnown()) {
            if (errorWord == null) {
                errorWord = new ErrorWord();
                errorWord.setWordId(dto.getWordId());
                errorWord.setUserId(userId);
                errorWord.setErrorCount(1);
                errorWordMapper.insert(errorWord);
            } else {
                errorWord.setErrorCount(errorWord.getErrorCount() + 1);
                errorWordMapper.updateById(errorWord);
            }
        } else {
            if (errorWord != null) {
                errorWordMapper.deleteById(errorWord.getId());
            }
        }
    }

    public ProgressVO getProgress(String userId) {
        userId = userId == null ? "default" : userId;
        ProgressVO vo = new ProgressVO();
        vo.setTotalWords(wordMapper.countTotalWords());
        vo.setStudiedWords(studyRecordMapper.countStudiedWords(userId));
        vo.setKnownWords(studyRecordMapper.countKnownWords(userId));
        vo.setUnknownWords(studyRecordMapper.countUnknownWords(userId));
        vo.setErrorWords(errorWordMapper.countErrorWords(userId));
        
        if (vo.getTotalWords() > 0) {
            double rate = (double) vo.getStudiedWords() / vo.getTotalWords() * 100;
            vo.setProgressRate(Math.round(rate * 100.0) / 100.0);
        } else {
            vo.setProgressRate(0.0);
        }
        return vo;
    }

    public List<Word> getAllWords() {
        return this.list();
    }
}
