package com.lzq.tilaswebbackend.service.impl;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.domain.Emp;
import com.lzq.tilaswebbackend.domain.EmpExpr;
import com.lzq.tilaswebbackend.dto.EmpQuery;
import com.lzq.tilaswebbackend.dto.EmpSaveRequest;
import com.lzq.tilaswebbackend.mapper.EmpExprMapper;
import com.lzq.tilaswebbackend.mapper.EmpMapper;
import com.lzq.tilaswebbackend.service.EmpService;
import com.lzq.tilaswebbackend.vo.EmpDetailVo;
import com.lzq.tilaswebbackend.vo.EmpRowVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class EmpServiceImpl implements EmpService {

    private final EmpMapper empMapper;
    private final EmpExprMapper empExprMapper;

    public EmpServiceImpl(EmpMapper empMapper, EmpExprMapper empExprMapper) {
        this.empMapper = empMapper;
        this.empExprMapper = empExprMapper;
    }

    @Override
    public PageResult<EmpRowVo> page(EmpQuery query) {
        int page = query.getPage() == null || query.getPage() < 1 ? 1 : query.getPage();
        int pageSize = query.getPageSize() == null || query.getPageSize() < 1 ? 10 : query.getPageSize();
        int offset = (page - 1) * pageSize;
        Long total = empMapper.count(query);
        List<EmpRowVo> rows = empMapper.page(query, offset, pageSize);
        return new PageResult<>(total, rows);
    }

    @Override
    @Transactional
    public void delete(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        empMapper.deleteByIds(ids);
        // expr 依赖 empId，这里不做强一致级联（可按需补充外键或手动删除）
    }

    @Override
    @Transactional
    public void add(EmpSaveRequest req) {
        Emp emp = new Emp();
        emp.setUsername(req.getUsername());
        emp.setPassword(req.getPassword() == null ? "123456" : req.getPassword());
        emp.setName(req.getName());
        emp.setGender(req.getGender());
        emp.setImage(req.getImage());
        emp.setDeptId(req.getDeptId());
        emp.setEntryDate(req.getEntryDate());
        emp.setJob(req.getJob());
        emp.setPhone(req.getPhone());
        emp.setSalary(req.getSalary());
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);

        saveExprList(emp.getId(), req);
    }

    @Override
    public EmpDetailVo getById(Integer id) {
        EmpDetailVo vo = empMapper.getById(id);
        if (vo == null) {
            return null;
        }
        vo.setExprList(empExprMapper.listByEmpId(id));
        return vo;
    }

    @Override
    @Transactional
    public void update(EmpSaveRequest req) {
        Emp emp = new Emp();
        emp.setId(req.getId());
        emp.setUsername(req.getUsername());
        if (req.getPassword() != null && !req.getPassword().isBlank()) {
            emp.setPassword(req.getPassword());
        }
        emp.setName(req.getName());
        emp.setGender(req.getGender());
        emp.setImage(req.getImage());
        emp.setDeptId(req.getDeptId());
        emp.setEntryDate(req.getEntryDate());
        emp.setJob(req.getJob());
        emp.setPhone(req.getPhone());
        emp.setSalary(req.getSalary());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);

        empExprMapper.deleteByEmpId(req.getId());
        saveExprList(req.getId(), req);
    }

    @Override
    public List<Emp> listAll() {
        return empMapper.listAll();
    }

    @Override
    public Emp login(String username, String password) {
        return empMapper.findByUsernameAndPassword(username, password);
    }

    private void saveExprList(Integer empId, EmpSaveRequest req) {
        if (req.getExprList() == null || req.getExprList().isEmpty()) {
            return;
        }
        List<EmpExpr> exprs = new ArrayList<>();
        for (var e : req.getExprList()) {
            if (e == null) continue;
            EmpExpr expr = new EmpExpr();
            expr.setEmpId(empId);
            expr.setBegin(e.getBegin());
            expr.setEnd(e.getEnd());
            expr.setCompany(e.getCompany());
            expr.setJob(e.getJob());
            if (Objects.nonNull(expr.getBegin()) || Objects.nonNull(expr.getEnd())
                    || (expr.getCompany() != null && !expr.getCompany().isBlank())
                    || (expr.getJob() != null && !expr.getJob().isBlank())) {
                exprs.add(expr);
            }
        }
        if (!exprs.isEmpty()) {
            empExprMapper.insertBatch(exprs);
        }
    }
}

