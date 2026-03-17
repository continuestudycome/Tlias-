package com.lzq.tilaswebbackend.service.impl;

import com.lzq.tilaswebbackend.common.PageResult;
import com.lzq.tilaswebbackend.domain.Student;
import com.lzq.tilaswebbackend.dto.StudentQuery;
import com.lzq.tilaswebbackend.dto.StudentSaveRequest;
import com.lzq.tilaswebbackend.mapper.StudentMapper;
import com.lzq.tilaswebbackend.service.StudentService;
import com.lzq.tilaswebbackend.vo.StudentRowVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @Override
    public PageResult<StudentRowVo> page(StudentQuery q) {
        int page = q.getPage() == null || q.getPage() < 1 ? 1 : q.getPage();
        int pageSize = q.getPageSize() == null || q.getPageSize() < 1 ? 10 : q.getPageSize();
        int offset = (page - 1) * pageSize;
        Long total = studentMapper.count(q);
        List<StudentRowVo> rows = studentMapper.page(q, offset, pageSize);
        return new PageResult<>(total, rows);
    }

    @Override
    @Transactional
    public void delete(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return;
        studentMapper.deleteByIds(ids);
    }

    @Override
    @Transactional
    public void add(StudentSaveRequest req) {
        Student s = new Student();
        s.setName(req.getName());
        s.setNo(req.getNo());
        s.setGender(req.getGender());
        s.setPhone(req.getPhone());
        s.setDegree(req.getDegree());
        s.setIdCard(req.getIdCard());
        s.setIsCollege(req.getIsCollege());
        s.setAddress(req.getAddress());
        s.setGraduationDate(req.getGraduationDate());
        s.setClazzId(req.getClazzId());
        s.setViolationCount(0);
        s.setViolationScore(0);
        s.setCreateTime(LocalDateTime.now());
        s.setUpdateTime(LocalDateTime.now());
        studentMapper.insert(s);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    @Transactional
    public void update(StudentSaveRequest req) {
        Student s = new Student();
        s.setId(req.getId());
        s.setName(req.getName());
        s.setNo(req.getNo());
        s.setGender(req.getGender());
        s.setPhone(req.getPhone());
        s.setDegree(req.getDegree());
        s.setIdCard(req.getIdCard());
        s.setIsCollege(req.getIsCollege());
        s.setAddress(req.getAddress());
        s.setGraduationDate(req.getGraduationDate());
        s.setClazzId(req.getClazzId());
        s.setUpdateTime(LocalDateTime.now());
        studentMapper.update(s);
    }

    @Override
    @Transactional
    public void addViolation(Integer id, Integer score) {
        studentMapper.addViolation(id, score == null ? 0 : score);
    }

    @Override
    public List<StudentRowVo> degreeStatRaw() {
        return studentMapper.degreeStat();
    }

    @Override
    public List<StudentRowVo> countByClazzRaw() {
        return studentMapper.countByClazz();
    }
}

