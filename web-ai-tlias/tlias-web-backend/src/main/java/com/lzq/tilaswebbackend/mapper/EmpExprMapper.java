package com.lzq.tilaswebbackend.mapper;

import com.lzq.tilaswebbackend.domain.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    int insertBatch(@Param("list") List<EmpExpr> list);

    int deleteByEmpId(Integer empId);

    List<EmpExpr> listByEmpId(Integer empId);
}

