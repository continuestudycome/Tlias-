package com.lzq.tilaswebbackend.controller;

import com.lzq.tilaswebbackend.common.Result;
import com.lzq.tilaswebbackend.dto.StudentQuery;
import com.lzq.tilaswebbackend.dto.StudentSaveRequest;
import com.lzq.tilaswebbackend.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public Result<?> page(@RequestParam(required = false) String name,
                          @RequestParam(required = false) Integer degree,
                          @RequestParam(required = false) Integer clazzId,
                          @RequestParam Integer page,
                          @RequestParam Integer pageSize) {
        StudentQuery q = new StudentQuery();
        q.setName(name);
        q.setDegree(degree);
        q.setClazzId(clazzId);
        q.setPage(page);
        q.setPageSize(pageSize);
        return Result.success(studentService.page(q));
    }

    @DeleteMapping("/{ids}")
    public Result<Void> delete(@PathVariable String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .filter(s -> !s.isBlank())
                .map(Integer::valueOf)
                .collect(Collectors.toList());
        studentService.delete(idList);
        return Result.success();
    }

    @PostMapping
    public Result<Void> add(@Valid @RequestBody StudentSaveRequest req) {
        studentService.add(req);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Integer id) {
        return Result.success(studentService.getById(id));
    }

    @PutMapping
    public Result<Void> update(@Valid @RequestBody StudentSaveRequest req) {
        studentService.update(req);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result<Void> violation(@PathVariable Integer id, @PathVariable Integer score) {
        studentService.addViolation(id, score);
        return Result.success();
    }
}

