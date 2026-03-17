package com.lzq.tilaswebbackend.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Getter
@Setter
@AllArgsConstructor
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

