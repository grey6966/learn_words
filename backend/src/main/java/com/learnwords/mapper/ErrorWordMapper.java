package com.learnwords.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learnwords.entity.ErrorWord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ErrorWordMapper extends BaseMapper<ErrorWord> {

    @Select("SELECT COUNT(*) FROM error_words WHERE user_id = #{userId}")
    Integer countErrorWords(@Param("userId") String userId);
}
