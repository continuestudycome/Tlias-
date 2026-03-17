package com.lzq.tilaswebbackend.service.impl;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.domain.OperateLog;
import com.lzq.tilaswebbackend.mapper.OperateLogMapper;
import com.lzq.tilaswebbackend.service.OperateLogService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperateLogServiceImpl implements OperateLogService {

    private final OperateLogMapper operateLogMapper;

    public OperateLogServiceImpl(OperateLogMapper operateLogMapper) {
        this.operateLogMapper = operateLogMapper;
    }

    @Override
    public PageResult<OperateLog> page(int page, int pageSize) {
        int p = page < 1 ? 1 : page;
        int ps = pageSize < 1 ? 10 : pageSize;
        int offset = (p - 1) * ps;
        Long total = operateLogMapper.count();
        List<OperateLog> rows = operateLogMapper.page(offset, ps);
        return new PageResult<>(total, rows);
    }
}

