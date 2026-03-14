package com.lzq.tilaswebbackend.vo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ClazzRowVo {
    private Integer id;
    private String name;
    private String room;
    private LocalDate beginDate;
    private LocalDate endDate;
    private Integer masterId;
    private String masterName;
    private String status;
    private Integer subject;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

