package com.lzq.tilaswebbackend.service;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.domain.Clazz;
import com.lzq.tilaswebbackend.dto.ClazzQuery;
import com.lzq.tilaswebbackend.dto.ClazzSaveRequest;
import com.lzq.tilaswebbackend.vo.ClazzRowVo;

import java.util.List;

public interface ClazzService {
    PageResult<ClazzRowVo> page(ClazzQuery q);

    void delete(Integer id);

    void add(ClazzSaveRequest req);

    Clazz getById(Integer id);

    void update(ClazzSaveRequest req);

    List<Clazz> listAll();
}

