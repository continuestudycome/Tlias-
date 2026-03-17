package com.lzq.tilaswebbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
public class EmpSaveRequest {
    private Integer id;

    @NotBlank(message = "用户名不能为空")
    private String username;

    private String password;

    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotNull(message = "性别不能为空")
    private Integer gender;

    private String image;
    private Integer deptId;
    private LocalDate entryDate;
    private Integer job;
    private String phone;
    private Integer salary;

    private List<EmpExprRequest> exprList;
}

