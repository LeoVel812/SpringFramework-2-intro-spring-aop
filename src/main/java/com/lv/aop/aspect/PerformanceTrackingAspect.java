package com.lv.aop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
@Aspect
public class PerformanceTrackingAspect {
    private static final Logger log = LoggerFactory.getLogger(PerformanceTrackingAspect.class);

//    @Around("com.lv.aop.aspect.CommonPointcutConfig.businessPackageConfig()")
    // Only track @TrackTime annotated methods
    @Around("com.lv.aop.aspect.CommonPointcutConfig.trackTimeAnnotation()")
    public Object findExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        // Start a timer
        long startNanos = System.nanoTime();

        // Execute the method
        Object returnValue = proceedingJoinPoint.proceed();

        // Stop the timer
        long elapsedNanos = System.nanoTime() - startNanos;
        log.info("Around Aspect - Method executed: {} in: {} ns", proceedingJoinPoint, elapsedNanos);

        return returnValue;
    }
}
