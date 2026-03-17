package com.lzq.tilaswebbackend.vo;

import com.lzq.tilaswebbackend.domain.EmpExpr;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
public class EmpDetailVo {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private Integer gender;
    private String image;
    private Integer job;
    private Integer salary;
    private LocalDate entryDate;
    private Integer deptId;
    private String phone;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    private List<EmpExpr> exprList;
}

