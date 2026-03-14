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
        var emp = empService.login(req.getUsername(), req.getPassword());
        if (emp == null) {
            return Result.error("用户名或密码错误");
        }
        var claims = new HashMap<String, Object>();
        claims.put("id", emp.getId());
        claims.put("username", emp.getUsername());
        String token = jwtUtil.generate(claims);
        return Result.success(new LoginVo(emp.getId(), emp.getUsername(), emp.getName(), token));
    }
}

