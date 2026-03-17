package com.lzq.tilaswebbackend;

import com.lzq.tilaswebbackend.domain.Emp;
import com.lzq.tilaswebbackend.mapper.EmpMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MybatisTest {
    @Autowired
    private EmpMapper empMapper;
    @Test
    public void testMybatis() {
        List<Emp> list = empMapper.listAll();
        for (Emp emp : list) {
            System.out.println(emp);
        }
    }
}
