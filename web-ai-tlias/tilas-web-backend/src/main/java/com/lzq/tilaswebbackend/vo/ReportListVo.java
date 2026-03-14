package com.lzq.tilaswebbackend.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ReportListVo {
    private List<String> clazzList;
    private List<Integer> dataList;
}

