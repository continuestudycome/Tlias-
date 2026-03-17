package com.lzq.tliaswebmyself.service;

import com.lzq.tliaswebmyself.domain.Dept;
import com.lzq.tliaswebmyself.dto.DeptSaveRequest;

import java.util.List;

public interface DeptService {

    List<Dept> findAll();

    void deleteById(Integer id);

    void add(String name);

    Dept getById(Integer id);

    void update(Integer id, String name);
}

