package com.lzq.tliaswebmyself.mapper;

import com.lzq.tliaswebmyself.domain.Dept;
import com.lzq.tliaswebmyself.dto.DeptSaveRequest;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DeptMapper {

    List<Dept> findAll();   // 查询所有部门

    void deleteById(Integer id);    // 删除部门

    void add(Dept dept); // 添加部门

    Dept getById(Integer id);

    void update(Dept dept); // 更新部门
}

