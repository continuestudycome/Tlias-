package com.lzq.tilaswebbackend.auth;

import com.lzq.tilaswebbackend.common.UnauthorizedException;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class AuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    public AuthInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String uri = request.getRequestURI();
        if (uri.equals("/login") || uri.startsWith("/uploads") || uri.startsWith("/static")) {
            return true;
        }

        String token = request.getHeader("token");
        if (token == null || token.isBlank()) {
            throw new UnauthorizedException("未登录");
        }
        Claims claims;
        try {
            claims = jwtUtil.parse(token);
        } catch (Exception e) {
            throw new UnauthorizedException("未登录");
        }
        request.setAttribute("claims", claims);
        return true;
    }
}

