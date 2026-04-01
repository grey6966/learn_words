package com.learnwords.dto;

import lombok.Data;

@Data
public class WordStudyDTO {
    private Long wordId;
    private String userId;
    private Boolean known;
}
