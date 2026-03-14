package com.lzq.tilaswebbackend.controller;

import com.lzq.tilaswebbackend.common.Result;
import com.lzq.tilaswebbackend.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/report")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/empGenderData")
    public Result<?> empGenderData() {
        return Result.success(reportService.empGenderData());
    }

    @GetMapping("/empJobData")
    public Result<?> empJobData() {
        return Result.success(reportService.empJobData());
    }

    @GetMapping("/studentDegreeData")
    public Result<?> studentDegreeData() {
        return Result.success(reportService.studentDegreeData());
    }

    @GetMapping("/studentCountData")
    public Result<?> studentCountData() {
        return Result.success(reportService.studentCountData());
    }
}

