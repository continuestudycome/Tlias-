package com.lzq.tilaswebbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Getter
@Setter
@AllArgsConstructor
public class EmpExprRequest {
    private Integer id;
    private LocalDate begin;
    private LocalDate end;
    private String company;
    private String job;
}

