package com.lzq.tilaswebbackend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmpQuery {
    private String name;
    private Integer gender;
    private LocalDate begin;
    private LocalDate end;
    private Integer page;
    private Integer pageSize;
}

