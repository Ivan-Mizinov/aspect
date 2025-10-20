package com.example.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class AroundAdviceAspect {

    @Around("execution(* com.example.service.CalculatorService.calculate(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();

            long endTime = System.currentTimeMillis();
            System.out.println("Метод " + joinPoint.getSignature().getName() +
                    " выполнен за " + (endTime - startTime) + " мс");

            return result;
        } catch (Throwable e) {
            throw e;
        }
    }
}
