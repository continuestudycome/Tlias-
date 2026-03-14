package com.lzq.tilaswebbackend.service.impl;

import com.lzq.tilaswebbackend.domain.Dept;
import com.lzq.tilaswebbackend.mapper.DeptMapper;
import com.lzq.tilaswebbackend.service.DeptService;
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
    public List<Dept> list() {
        return deptMapper.list();
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        deptMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void add(String name) {
        Dept dept = new Dept();
        dept.setName(name);
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
    }

    @Override
    public Dept getById(Integer id) {
        return deptMapper.getById(id);
    }

    @Override
    @Transactional
    public void update(Integer id, String name) {
        Dept dept = new Dept();
        dept.setId(id);
        dept.setName(name);
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}

