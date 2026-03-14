package com.lzq.tilaswebbackend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ClazzQuery {
    private String name;
    private LocalDate begin;
    private LocalDate end;
    private Integer page;
    private Integer pageSize;
}

