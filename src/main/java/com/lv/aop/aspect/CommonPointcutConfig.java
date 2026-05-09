package com.lv.aop.aspect;

import org.aspectj.lang.annotation.Pointcut;

public class CommonPointcutConfig {
    @Pointcut("execution(* com.lv.aop.*.*.*(..))")
    public void businessAndDataPackageConfig() {
    }

    @Pointcut("execution(* com.lv.aop.business.*.*(..))")
    public void businessPackageConfig() {
    }

    @Pointcut("execution(* com.lv.aop.data.*.*(..))")
    public void dataPackageConfig() {
    }

    @Pointcut("bean(*Service*)")
    public void packageConfigUsingBean() {
    }

    @Pointcut("@annotation(com.lv.aop.annotation.TrackTime)")
    public void trackTimeAnnotation() {
    }
}
