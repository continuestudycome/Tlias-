package com.lzq.tliaswebmyself.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeptSaveRequest {
    private Integer id;

    @NotBlank(message = "部门名称不能为空")
    private String name;
}

