package com.lzq.tilaswebbackend.mapper;

import com.lzq.tilaswebbackend.domain.OperateLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OperateLogMapper {
    int insert(OperateLog log);

    Long count();

    List<OperateLog> page(@Param("offset") int offset, @Param("limit") int limit);
}

