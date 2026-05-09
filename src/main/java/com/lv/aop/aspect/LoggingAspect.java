package com.lv.aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
@Aspect
public class LoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    // When - Pointcut : expression that identifies method calls to be intercepted
    // execution(* package.*.*(..))
    // Before - just before executing a method
//    @Before("execution(* com.lv.aop.business.*.*(..))")
//    @Before("execution(* com.lv.aop.data.*.*(..))")
    @Before("execution(* com.lv.aop.*.*.*(..))")
    public void logMethodCallBeforeExecution(JoinPoint joinPoint) {
        // Advice: code to execute
        log.info("Before Aspect - Method called: {}", joinPoint);
//        log.info("Before Aspect - Method args: {}", joinPoint.getArgs());
    }
    // Aspect: Advice + Pointcut
    // Weaver: Framework that implements the aspect, AspectJ or Spring AOP
    // Join Point: when pointcut condition is true, the advice is executed
    // A specific execution instance of advice is called a JoinPoint

    @After("execution(* com.lv.aop.*.*.*(..))")
    public void logMethodCallAfterExecution(JoinPoint joinPoint) {
        // Advice: code to execute
        log.info("After Aspect - Method called: {}", joinPoint);
    }

    @AfterThrowing(pointcut = "execution(* com.lv.aop.*.*.*(..))",
            throwing = "exception")
    public void logMethodCallAfterException(JoinPoint joinPoint, Exception exception) {
        // Advice: code to execute
        log.info("AfterThrowing Aspect - Method called: {}, has thrown an exception: {}", joinPoint, exception);
    }

    @AfterReturning(pointcut = "execution(* com.lv.aop.*.*.*(..))",
            returning = "result")
    public void logMethodCallAfterSuccessfulExecution(JoinPoint joinPoint, Object result) {
        // Advice: code to execute
        log.info("AfterReturning Aspect - Method called: {}, result: {}", joinPoint, result);
    }
}
