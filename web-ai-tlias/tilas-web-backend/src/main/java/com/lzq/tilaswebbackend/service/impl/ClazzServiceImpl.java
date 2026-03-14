package com.lzq.tilaswebbackend.service.impl;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.domain.Clazz;
import com.lzq.tilaswebbackend.dto.ClazzQuery;
import com.lzq.tilaswebbackend.dto.ClazzSaveRequest;
import com.lzq.tilaswebbackend.mapper.ClazzMapper;
import com.lzq.tilaswebbackend.service.ClazzService;
import com.lzq.tilaswebbackend.vo.ClazzRowVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    private final ClazzMapper clazzMapper;

    public ClazzServiceImpl(ClazzMapper clazzMapper) {
        this.clazzMapper = clazzMapper;
    }

    @Override
    public PageResult<ClazzRowVo> page(ClazzQuery q) {
        int page = q.getPage() == null || q.getPage() < 1 ? 1 : q.getPage();
        int pageSize = q.getPageSize() == null || q.getPageSize() < 1 ? 10 : q.getPageSize();
        int offset = (page - 1) * pageSize;
        Long total = clazzMapper.count(q);
        List<ClazzRowVo> rows = clazzMapper.page(q, offset, pageSize);
        LocalDate now = LocalDate.now();
        for (ClazzRowVo row : rows) {
            row.setStatus(calcStatus(row.getBeginDate(), now));
        }
        return new PageResult<>(total, rows);
    }

    private String calcStatus(LocalDate begin, LocalDate now) {
        if (begin == null) return null;
        return begin.isAfter(now) ? "未开班" : "已开班";
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        clazzMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void add(ClazzSaveRequest req) {
        Clazz c = new Clazz();
        c.setName(req.getName());
        c.setRoom(req.getRoom());
        c.setBeginDate(req.getBeginDate());
        c.setEndDate(req.getEndDate());
        c.setMasterId(req.getMasterId());
        c.setSubject(req.getSubject());
        c.setCreateTime(LocalDateTime.now());
        c.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(c);
    }

    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    @Transactional
    public void update(ClazzSaveRequest req) {
        Clazz c = new Clazz();
        c.setId(req.getId());
        c.setName(req.getName());
        c.setRoom(req.getRoom());
        c.setBeginDate(req.getBeginDate());
        c.setEndDate(req.getEndDate());
        c.setMasterId(req.getMasterId());
        c.setSubject(req.getSubject());
        c.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(c);
    }

    @Override
    public List<Clazz> listAll() {
        return clazzMapper.listAll();
    }
}

