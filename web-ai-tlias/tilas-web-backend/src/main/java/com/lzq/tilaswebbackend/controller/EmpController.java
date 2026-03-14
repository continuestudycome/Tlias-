package com.lzq.tilaswebbackend.controller;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.common.Result;
import com.lzq.tilaswebbackend.dto.EmpQuery;
import com.lzq.tilaswebbackend.dto.EmpSaveRequest;
import com.lzq.tilaswebbackend.service.EmpService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/emps")
public class EmpController {

    private final EmpService empService;

    public EmpController(EmpService empService) {
        this.empService = empService;
    }

    @GetMapping
    public Result<PageResult<?>> page(@RequestParam(required = false) String name,
                                      @RequestParam(required = false) Integer gender,
                                      @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                                      @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end,
                                      @RequestParam Integer page,
                                      @RequestParam Integer pageSize) {
        EmpQuery q = new EmpQuery();
        q.setName(name);
        q.setGender(gender);
        q.setBegin(begin);
        q.setEnd(end);
        q.setPage(page);
        q.setPageSize(pageSize);
        return Result.success(empService.page(q));
    }

    @DeleteMapping
    public Result<Void> delete(@RequestParam("ids") String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .filter(s -> !s.isBlank())
                .map(Integer::valueOf)
                .collect(Collectors.toList());
        empService.delete(idList);
        return Result.success();
    }

    @PostMapping
    public Result<Void> add(@Valid @RequestBody EmpSaveRequest req) {
        empService.add(req);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Integer id) {
        return Result.success(empService.getById(id));
    }

    @PutMapping
    public Result<Void> update(@Valid @RequestBody EmpSaveRequest req) {
        empService.update(req);
        return Result.success();
    }

    @GetMapping("/list")
    public Result<?> listAll() {
        return Result.success(empService.listAll());
    }
}

