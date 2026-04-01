package com.learnwords.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learnwords.entity.Word;
import com.learnwords.vo.WordDetailVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface WordMapper extends BaseMapper<Word> {

    @Select("SELECT w.id, w.word, w.phonetic, w.meaning, w.example_sentence, " +
            "COALESCE(sr.status, 0) as studyStatus " +
            "FROM words w " +
            "LEFT JOIN study_records sr ON w.id = sr.word_id AND sr.user_id = #{userId} " +
            "ORDER BY w.id " +
            "LIMIT #{limit}")
    List<WordDetailVO> selectRandomWords(@Param("userId") String userId, @Param("limit") Integer limit);

    @Select("SELECT COUNT(*) FROM words")
    Integer countTotalWords();

    @Select("SELECT w.id, w.word, w.phonetic, w.meaning, w.example_sentence, 2 as studyStatus " +
            "FROM words w " +
            "INNER JOIN error_words ew ON w.id = ew.word_id AND ew.user_id = #{userId} " +
            "ORDER BY ew.error_count DESC " +
            "LIMIT #{limit}")
    List<WordDetailVO> selectErrorWords(@Param("userId") String userId, @Param("limit") Integer limit);
}
