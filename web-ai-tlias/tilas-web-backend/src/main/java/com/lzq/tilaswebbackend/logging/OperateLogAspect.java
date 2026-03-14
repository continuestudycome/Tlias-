package com.lzq.tilaswebbackend.logging;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lzq.tilaswebbackend.domain.OperateLog;
import com.lzq.tilaswebbackend.mapper.EmpMapper;
import com.lzq.tilaswebbackend.mapper.OperateLogMapper;
import io.jsonwebtoken.Claims;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Aspect
@Component
public class OperateLogAspect {

    private final OperateLogMapper operateLogMapper;
    private final EmpMapper empMapper;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public OperateLogAspect(OperateLogMapper operateLogMapper, EmpMapper empMapper) {
        this.operateLogMapper = operateLogMapper;
        this.empMapper = empMapper;
    }

    @Around("execution(* com.lzq.tilaswebbackend.controller..*(..)) && !execution(* com.lzq.tilaswebbackend.controller.ReportController.*(..)) && !execution(* com.lzq.tilaswebbackend.controller.UploadController.*(..))")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        Object ret;
        Throwable error = null;
        try {
            ret = pjp.proceed();
            return ret;
        } catch (Throwable t) {
            error = t;
            throw t;
        } finally {
            long cost = System.currentTimeMillis() - start;
            saveLog(pjp, retSafe(error), cost);
        }
    }

    private Object retSafe(Throwable error) {
        if (error != null) {
            return "EXCEPTION:" + error.getClass().getSimpleName();
        }
        return null;
    }

    private void saveLog(ProceedingJoinPoint pjp, Object ret, long cost) {
        try {
            OperateLog log = new OperateLog();
            log.setOperateTime(LocalDateTime.now());
            log.setClassName(pjp.getSignature().getDeclaringTypeName());
            log.setMethodName(pjp.getSignature().getName());
            log.setCostTime(cost);
            log.setMethodParams(objectMapper.writeValueAsString(pjp.getArgs()));
            if (ret != null) {
                log.setReturnValue(objectMapper.writeValueAsString(ret));
            }

            var attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attrs != null) {
                Object c = attrs.getRequest().getAttribute("claims");
                if (c instanceof Claims claims) {
                    Object idObj = claims.get("id");
                    if (idObj != null) {
                        Integer empId = Integer.valueOf(String.valueOf(idObj));
                        log.setOperateEmpId(empId);
                        var emp = empMapper.getById(empId);
                        if (emp != null) {
                            log.setOperateEmpName(emp.getName());
                        }
                    }
                }
            }
            operateLogMapper.insert(log);
        } catch (Exception ignored) {
        }
    }
}

