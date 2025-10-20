package com.example.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class MethodExecutionLoggingAspect {

    @Before("execution(* com.example.service.CalculatorService.calculate(..))")
    public void logMethodExecution(JoinPoint joinPoint) {
        System.out.println("Вызов метода: " + joinPoint.getSignature().getName() +
                ". Сервиса: " + joinPoint.getTarget().getClass().getSimpleName());
    }
}
