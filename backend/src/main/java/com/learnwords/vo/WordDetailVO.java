package com.learnwords.vo;

import lombok.Data;

@Data
public class WordDetailVO {
    private Long id;
    private String word;
    private String phonetic;
    private String meaning;
    private String exampleSentence;
    private Integer studyStatus;
}
