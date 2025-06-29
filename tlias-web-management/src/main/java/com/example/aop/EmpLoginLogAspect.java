package com.example.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import com.example.mapper.EmpLoginLogMapper;
import com.example.pojo.Emp;
import com.example.pojo.EmpLoginLog;
import com.example.pojo.LoginInfo;
import com.example.pojo.Result;      // 你的统一返回类型
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 记录员工登录日志的切面
 */
@Slf4j
@Aspect
@Component
public class EmpLoginLogAspect {

    @Autowired
    private EmpLoginLogMapper empLoginLogMapper;

    @Around("execution(* com.example.controller.LoginController.login(..))")
    public Object logLogin(ProceedingJoinPoint joinPoint) throws Throwable {
        Emp param = (Emp) joinPoint.getArgs()[0];       // 唯一参数
        long start = System.currentTimeMillis();

        short isSuccess = 0;
        String jwt = null;
        Object ret;

        try {
            ret = joinPoint.proceed();                  // 调业务
            Result res = (Result) ret;
            isSuccess = (short) (res.getCode() == 1 ? 1 : 0);
            if (isSuccess == 1) {
                jwt = ((LoginInfo) res.getData()).getToken();
            }
        } finally {
            EmpLoginLog log = new EmpLoginLog(
                    null,
                    param.getUsername(),
                    param.getPassword(),
                    LocalDateTime.now(),
                    isSuccess,
                    jwt,
                    System.currentTimeMillis() - start
            );
            empLoginLogMapper.insert(log);
        }
        return ret;
    }

}
