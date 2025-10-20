package com.example.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class AfterReturningAdviceAspect {

    @AfterReturning("execution(* com.example.model.Employee.getName())")
    public void afterReturning(JoinPoint joinPoint) {
        System.out.println("Совет после вызовом метода: " + joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName());
    }
}
