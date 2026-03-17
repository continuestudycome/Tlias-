package com.lzq.tilaswebbackend.service;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.domain.OperateLog;

public interface OperateLogService {
    PageResult<OperateLog> page(int page, int pageSize);
}

