package com.example.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    @Pointcut("execution(* com.example.demo.service..*.*(..))")
    public void serviceLayer() {
    }

    @AfterThrowing(pointcut = "serviceLayer()", throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        String exceptionType = exception.getClass().getName();
        String message = exception.getMessage();

        log.error("Exception dans la méthode {} : type={}, message={}", methodName, exceptionType, message);
    }
}
