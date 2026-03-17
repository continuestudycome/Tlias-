package com.lzq.tilaswebbackend.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
public class ReportListVo {
    private List<String> clazzList;
    private List<Integer> dataList;
}

