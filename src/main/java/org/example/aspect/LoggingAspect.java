package org.example.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* org.example.service.*.*(..))")
    public void allServiceMethods() {}

    @Pointcut("execution(String org.example.service.*.*(..))")
    public void stringReturnMethods() {}

    @Pointcut("execution(* org.example.service.UniversityService.throwError(..))")
    public void errorMethod() {}

    @Before("allServiceMethods()")
    public void logBefore(JoinPoint jp) {
        System.out.println("[BEFORE] " + jp.getSignature().toShortString());
    }

    @AfterReturning(pointcut = "stringReturnMethods()", returning = "res")
    public void logAfterReturn(JoinPoint jp, Object res) {
        System.out.println("[AFTER RETURN] " + jp.getSignature().getName() + " -> " + res);
    }

    @AfterThrowing(pointcut = "errorMethod()", throwing = "ex")
    public void logAfterThrow(Throwable ex) {
        System.out.println("[AFTER THROW] " + ex.getMessage());
    }
}
