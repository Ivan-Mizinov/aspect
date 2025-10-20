package com.example.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class AfterThrowingAdviceAspect {

    @AfterThrowing(
            pointcut = "execution(* com.example.service.CalculatorService.divide(..))",
            throwing = "ex"
    )
    public void handleException(JoinPoint joinPoint, Exception ex) {
        System.out.println("Обработано исключение деления на ноль");
        ex.printStackTrace();
    }
}
