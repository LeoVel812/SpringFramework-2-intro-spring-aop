package com.lv.aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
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
    @Before("com.lv.aop.aspect.CommonPointcutConfig.businessAndDataPackageConfig()")
    public void logMethodCallBeforeExecution(JoinPoint joinPoint) {
        // Advice: code to execute
        log.info("Before Aspect - Method called: {}", joinPoint);
//        log.info("Before Aspect - Method args: {}", joinPoint.getArgs());
    }
    // Aspect: Advice + Pointcut
    // Weaver: Framework that implements the aspect, AspectJ or Spring AOP
    // Join Point: when pointcut condition is true, the advice is executed
    // A specific execution instance of advice is called a JoinPoint

    @After("com.lv.aop.aspect.CommonPointcutConfig.businessAndDataPackageConfig()")
    public void logMethodCallAfterExecution(JoinPoint joinPoint) {
        // Advice: code to execute
        log.info("After Aspect - Method called: {}", joinPoint);
    }

    @AfterThrowing(pointcut = "com.lv.aop.aspect.CommonPointcutConfig.businessAndDataPackageConfig()",
            throwing = "exception")
    public void logMethodCallAfterException(JoinPoint joinPoint, Exception exception) {
        // Advice: code to execute
        log.info("AfterThrowing Aspect - Method called: {}, has thrown an exception: {}", joinPoint, exception);
    }

    @AfterReturning(pointcut = "com.lv.aop.aspect.CommonPointcutConfig.businessAndDataPackageConfig()",
            returning = "result")
    public void logMethodCallAfterSuccessfulExecution(JoinPoint joinPoint, Object result) {
        // Advice: code to execute
        log.info("AfterReturning Aspect - Method called: {}, result: {}", joinPoint, result);
    }

    @Before("com.lv.aop.aspect.CommonPointcutConfig.packageConfigUsingBean()")
    public void logBeanCallBeforeExecution(JoinPoint joinPoint) {
        // Advice: code to execute
        log.info("Before Aspect - bean called: {}", joinPoint);
    }
}
