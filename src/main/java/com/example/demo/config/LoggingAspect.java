package com.example.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* com.example.demo.service..*.*(..))")
    public void serviceLayer() {
    }

    @Before("serviceLayer()")
    public void logBefore(JoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getName();
        String[] parameterNames = signature.getParameterNames();
        Object[] parameterValues = joinPoint.getArgs();

        StringBuilder params = new StringBuilder();
        if (parameterNames != null) {
            for (int i = 0; i < parameterNames.length; i++) {
                params.append(parameterNames[i])
                      .append("=")
                      .append(parameterValues[i]);
                if (i < parameterNames.length - 1) {
                    params.append(", ");
                }
            }
        } else {
            params.append(Arrays.toString(parameterValues));
        }

        log.info("Appel de la méthode {} avec les paramètres : {}", methodName, params);
    }

    @After("serviceLayer()")
    public void logAfter(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        log.info("Fin de l'exécution de la méthode {}", methodName);
    }
}
