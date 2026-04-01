package com.learnwords.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("error_words")
public class ErrorWord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long wordId;
    private String userId;
    private Integer errorCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
