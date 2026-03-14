package com.lzq.tilaswebbackend.service;

import com.lzq.tilaswebbackend.domain.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> list();

    void delete(Integer id);

    void add(String name);

    Dept getById(Integer id);

    void update(Integer id, String name);
}

