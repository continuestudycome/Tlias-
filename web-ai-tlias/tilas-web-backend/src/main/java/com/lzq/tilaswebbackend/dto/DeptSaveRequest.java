package com.lzq.tilaswebbackend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DeptSaveRequest {
    private Integer id;

    @NotBlank(message = "部门名称不能为空")
    private String name;
}

