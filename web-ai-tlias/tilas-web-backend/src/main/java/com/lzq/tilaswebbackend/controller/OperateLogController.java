package com.lzq.tilaswebbackend.controller;

import com.lzq.tilaswebbackend.common.Result;
import com.lzq.tilaswebbackend.service.OperateLogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
public class OperateLogController {

    private final OperateLogService operateLogService;

    public OperateLogController(OperateLogService operateLogService) {
        this.operateLogService = operateLogService;
    }

    @GetMapping("/page")
    public Result<?> page(@RequestParam Integer page, @RequestParam Integer pageSize) {
        return Result.success(operateLogService.page(page, pageSize));
    }
}

