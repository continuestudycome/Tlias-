package com.lzq.tilaswebbackend.service;

import com.lzq.tilaswebbackend.vo.NameValueVo;
import com.lzq.tilaswebbackend.vo.ReportListVo;

import java.util.List;

public interface ReportService {
    List<NameValueVo> empGenderData();

    ReportListVo empJobData();

    List<NameValueVo> studentDegreeData();

    ReportListVo studentCountData();
}

