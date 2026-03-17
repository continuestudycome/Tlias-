package com.lzq.tliaswebmyself.service.impl;

import com.lzq.tliaswebmyself.domain.Dept;
import com.lzq.tliaswebmyself.dto.DeptSaveRequest;
import com.lzq.tliaswebmyself.mapper.DeptMapper;
import com.lzq.tliaswebmyself.service.DeptService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    private final DeptMapper deptMapper;

    public DeptServiceImpl(DeptMapper deptMapper) {
        this.deptMapper = deptMapper;
    }

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    @Transactional
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void add(String name) {
        Dept dept = new Dept();
        dept.setName(name);
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.add(dept);
    }

    @Override
    public Dept getById(Integer id) {
        return deptMapper.getById(id);
    }

    @Override
    public void update(Integer id, String name) {
        Dept dept = deptMapper.getById(id);
        if (dept == null) {
            throw new IllegalArgumentException("部门不存在");
        }
        dept.setName(name);
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}

