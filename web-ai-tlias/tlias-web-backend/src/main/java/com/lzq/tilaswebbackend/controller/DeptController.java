package com.lzq.tilaswebbackend.controller;

import com.lzq.tilaswebbackend.common.Result;
import com.lzq.tilaswebbackend.dto.DeptSaveRequest;
import com.lzq.tilaswebbackend.service.DeptService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/depts")
public class DeptController {

    private final DeptService deptService;

    public DeptController(DeptService deptService) {
        this.deptService = deptService;
    }

    @GetMapping
    public Result<?> list() {
        return Result.success(deptService.list());
    }

    @DeleteMapping
    public Result<Void> delete(@RequestParam("id") Integer id) {
        deptService.delete(id);
        return Result.success();
    }

    @PostMapping
    public Result<Void> add(@Valid @RequestBody DeptSaveRequest req) {
        deptService.add(req.getName());
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Integer id) {
        return Result.success(deptService.getById(id));
    }

    @PutMapping
    public Result<Void> update(@Valid @RequestBody DeptSaveRequest req) {
        deptService.update(req.getId(), req.getName());
        return Result.success();
    }
}

