package com.example.crud.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    //
    // Syntax of advice : return type,class name.method-name(args) before is an advice

//    @Before("execution(* com.example.crud.Service.StudentService.*(..))")
//
//    public void logMethordCall(){
//        LOGGER.info("Method called");
//    }

    @Before("execution(* com.example.crud.Service.StudentService.getAlldata(..))")

    public void logMethordCall(JoinPoint jp){
        LOGGER.info("Method called"+jp.getSignature().getName());
    }

    @After("execution(* com.example.crud.Service.StudentService.getAlldata(..))")

    public void logMethordCallAfter(JoinPoint jp){
        LOGGER.info("Method called"+jp.getSignature().getName());
    }

}
