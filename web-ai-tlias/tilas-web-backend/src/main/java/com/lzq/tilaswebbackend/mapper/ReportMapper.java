package com.lzq.tilaswebbackend.mapper;

import com.lzq.tilaswebbackend.vo.NameValueVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReportMapper {
    List<NameValueVo> empGenderData();

    List<NameValueVo> empJobData();

    List<NameValueVo> studentDegreeData();

    List<NameValueVo> studentCountByClazz();
}

