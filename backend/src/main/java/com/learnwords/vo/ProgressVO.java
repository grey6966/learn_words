package com.learnwords.vo;

import lombok.Data;

@Data
public class ProgressVO {
    private Integer totalWords;
    private Integer studiedWords;
    private Integer knownWords;
    private Integer unknownWords;
    private Integer errorWords;
    private Double progressRate;
}
