package com.lzq.tilaswebbackend.service;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.dto.StudentQuery;
import com.lzq.tilaswebbackend.dto.StudentSaveRequest;
import com.lzq.tilaswebbackend.domain.Student;
import com.lzq.tilaswebbackend.vo.StudentRowVo;

import java.util.List;

public interface StudentService {
    PageResult<StudentRowVo> page(StudentQuery q);

    void delete(List<Integer> ids);

    void add(StudentSaveRequest req);

    Student getById(Integer id);

    void update(StudentSaveRequest req);

    void addViolation(Integer id, Integer score);

    List<StudentRowVo> degreeStatRaw();

    List<StudentRowVo> countByClazzRaw();
}

