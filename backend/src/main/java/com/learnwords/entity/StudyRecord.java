package com.learnwords.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("study_records")
public class StudyRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long wordId;
    private String userId;
    private Integer status;
    private Integer studyCount;
    private Integer correctCount;
    private LocalDateTime lastStudyTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
