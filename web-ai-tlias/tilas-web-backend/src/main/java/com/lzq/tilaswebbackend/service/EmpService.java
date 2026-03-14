package com.lzq.tilaswebbackend.service;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.domain.Emp;
import com.lzq.tilaswebbackend.dto.EmpQuery;
import com.lzq.tilaswebbackend.dto.EmpSaveRequest;
import com.lzq.tilaswebbackend.vo.EmpDetailVo;
import com.lzq.tilaswebbackend.vo.EmpRowVo;

import java.util.List;

public interface EmpService {
    PageResult<EmpRowVo> page(EmpQuery query);

    void delete(List<Integer> ids);

    void add(EmpSaveRequest req);

    EmpDetailVo getById(Integer id);

    void update(EmpSaveRequest req);

    List<Emp> listAll();

    Emp login(String username, String password);
}

