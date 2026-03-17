package com.lzq.tilaswebbackend.mapper;

import com.lzq.tilaswebbackend.domain.Clazz;
import com.lzq.tilaswebbackend.dto.ClazzQuery;
import com.lzq.tilaswebbackend.vo.ClazzRowVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ClazzMapper {
    Long count(ClazzQuery q);

    List<ClazzRowVo> page(@Param("q") ClazzQuery q, @Param("offset") int offset, @Param("limit") int limit);

    int deleteById(Integer id);

    int insert(Clazz clazz);

    Clazz getById(Integer id);

    int update(Clazz clazz);

    List<Clazz> listAll();
}

