package com.lzq.tilaswebbackend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmpExprRequest {
    private Integer id;
    private LocalDate begin;
    private LocalDate end;
    private String company;
    private String job;
}

