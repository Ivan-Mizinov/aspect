package com.example.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class BeforeAdviceAspect {

    @Before("execution(* com.example.service.CalculatorService.calculate(..))")
    public void beforeCalculate(JoinPoint joinPoint) {
        System.out.println("Совет перед вызовом метода: " + joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName());
    }
}
