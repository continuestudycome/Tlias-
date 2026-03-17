package com.lzq.tilaswebbackend.controller;

import com.lzq.tilaswebbackend.auth.JwtUtil;
import com.lzq.tilaswebbackend.common.Result;
import com.lzq.tilaswebbackend.dto.LoginRequest;
import com.lzq.tilaswebbackend.service.EmpService;
import com.lzq.tilaswebbackend.vo.LoginVo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
public class AuthController {

    private final EmpService empService;
    private final JwtUtil jwtUtil;

    public AuthController(EmpService empService, JwtUtil jwtUtil) {
        this.empService = empService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public Result<?> login(@Valid @RequestBody LoginRequest req) {
        try {
            System.out.println("登录请求 - username: " + req.getUsername() + ", password: " + req.getPassword());
            
            var emp = empService.login(req.getUsername(), req.getPassword());
            System.out.println("查询结果：" + (emp == null ? "null" : "找到用户"));
            
            if (emp == null) {
                return Result.error("用户名或密码错误");
            }
            
            var claims = new HashMap<String, Object>();
            claims.put("id", emp.getId());
            claims.put("username", emp.getUsername());
            
            String token = jwtUtil.generate(claims);
            System.out.println("生成的 token: " + token);
            
            return Result.success(new LoginVo(emp.getId(), emp.getUsername(), emp.getName(), token));
        } catch (Exception e) {
            System.err.println("登录处理异常：" + e.getMessage());
            e.printStackTrace();
            return Result.error("系统错误：" + e.getMessage());
        }
    }
}

