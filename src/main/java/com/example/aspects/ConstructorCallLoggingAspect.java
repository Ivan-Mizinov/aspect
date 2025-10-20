package com.example.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class ConstructorCallLoggingAspect {

    @Before("execution(com.example.model.Employee.new(..))")
    public void logConstructorCall(JoinPoint joinPoint) {
        System.out.println("Создается новый объект: " +
                joinPoint.getSignature().getDeclaringType().getSimpleName());
    }
}
