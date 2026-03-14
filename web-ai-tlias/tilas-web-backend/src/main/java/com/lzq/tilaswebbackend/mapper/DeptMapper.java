package com.lzq.tilaswebbackend.mapper;

import com.lzq.tilaswebbackend.domain.Dept;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DeptMapper {
    List<Dept> list();

    int deleteById(Integer id);

    int insert(Dept dept);

    Dept getById(Integer id);

    int update(Dept dept);
}

