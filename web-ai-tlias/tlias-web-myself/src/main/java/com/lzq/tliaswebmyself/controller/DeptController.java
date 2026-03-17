package com.lzq.tliaswebmyself.controller;

import com.lzq.tliaswebmyself.common.Result;
import com.lzq.tliaswebmyself.dto.DeptSaveRequest;
import com.lzq.tliaswebmyself.service.DeptService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/depts")
public class DeptController {

    private final DeptService deptService;

    public DeptController(DeptService deptService) {
        this.deptService = deptService;
    }

    /**
     * 查询所有部门
     */
    @GetMapping
    public Result<?> findAll() {
        return Result.success(deptService.findAll());
    }

    /**
     * 删除部门
     */
    @DeleteMapping
    public Result<Void> delete(@RequestParam("id") Integer id) {
        deptService.deleteById(id);
        return Result.success();
    }

    /**
     * 添加部门
     */
    @PostMapping
    public Result<Void> add(@RequestBody DeptSaveRequest request) {
        deptService.add(request.getName());
        return Result.success();
    }

    /**
     * 根据ID查询部门
     */
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Integer id) {
        return Result.success(deptService.getById(id));
    }

    /**
     * 更新部门
     */
    @PutMapping
    public Result<Void> update(@RequestBody DeptSaveRequest request) {
        deptService.update(request.getId(), request.getName());
        return Result.success();
    }
}

