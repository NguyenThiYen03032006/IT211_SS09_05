package com.it211_ss09_05;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {
    @AfterThrowing( pointcut = "execution(* com.it211_ss09_05.*(..))",throwing = "ex")
    public void logAfterThrowing(Exception ex){
        try{
            MDC.put("requestId", UUID.randomUUID().toString());
            log.error("He thong xay ra loi: {}",ex.getMessage(),ex);
        } finally {
            MDC.clear();
        }
    }
}
