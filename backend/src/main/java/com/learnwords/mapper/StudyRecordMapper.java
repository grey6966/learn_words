package com.learnwords.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learnwords.entity.StudyRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StudyRecordMapper extends BaseMapper<StudyRecord> {

    @Select("SELECT COUNT(DISTINCT word_id) FROM study_records " +
            "WHERE user_id = #{userId} AND status > 0")
    Integer countStudiedWords(@Param("userId") String userId);

    @Select("SELECT COUNT(DISTINCT word_id) FROM study_records " +
            "WHERE user_id = #{userId} AND status = 1")
    Integer countKnownWords(@Param("userId") String userId);

    @Select("SELECT COUNT(DISTINCT word_id) FROM study_records " +
            "WHERE user_id = #{userId} AND status = 2")
    Integer countUnknownWords(@Param("userId") String userId);
}
