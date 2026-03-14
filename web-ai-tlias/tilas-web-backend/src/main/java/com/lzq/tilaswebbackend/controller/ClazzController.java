package com.lzq.tilaswebbackend.controller;

import com.lzq.tilaswebbackend.common.Result;
import com.lzq.tilaswebbackend.dto.ClazzQuery;
import com.lzq.tilaswebbackend.dto.ClazzSaveRequest;
import com.lzq.tilaswebbackend.service.ClazzService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/clazzs")
public class ClazzController {

    private final ClazzService clazzService;

    public ClazzController(ClazzService clazzService) {
        this.clazzService = clazzService;
    }

    @GetMapping
    public Result<?> page(@RequestParam(required = false) String name,
                          @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                          @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end,
                          @RequestParam Integer page,
                          @RequestParam Integer pageSize) {
        ClazzQuery q = new ClazzQuery();
        q.setName(name);
        q.setBegin(begin);
        q.setEnd(end);
        q.setPage(page);
        q.setPageSize(pageSize);
        return Result.success(clazzService.page(q));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        clazzService.delete(id);
        return Result.success();
    }

    @PostMapping
    public Result<Void> add(@Valid @RequestBody ClazzSaveRequest req) {
        clazzService.add(req);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Integer id) {
        return Result.success(clazzService.getById(id));
    }

    @PutMapping
    public Result<Void> update(@Valid @RequestBody ClazzSaveRequest req) {
        clazzService.update(req);
        return Result.success();
    }

    @GetMapping("/list")
    public Result<?> listAll() {
        return Result.success(clazzService.listAll());
    }
}

