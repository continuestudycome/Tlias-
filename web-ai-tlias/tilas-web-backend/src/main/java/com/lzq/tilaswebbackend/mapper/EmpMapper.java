package com.lzq.tilaswebbackend.mapper;

import com.lzq.tilaswebbackend.domain.Emp;
import com.lzq.tilaswebbackend.dto.EmpQuery;
import com.lzq.tilaswebbackend.vo.EmpDetailVo;
import com.lzq.tilaswebbackend.vo.EmpRowVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmpMapper {

    Long count(EmpQuery query);

    List<EmpRowVo> page(@Param("q") EmpQuery query, @Param("offset") int offset, @Param("limit") int limit);

    int deleteByIds(@Param("ids") List<Integer> ids);

    int insert(Emp emp);

    int update(Emp emp);

    EmpDetailVo getById(Integer id);

    List<Emp> listAll();

    Emp findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);
}

