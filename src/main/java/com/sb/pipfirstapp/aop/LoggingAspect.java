package com.sb.pipfirstapp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);


    @Before("execution(* com.sb.pipfirstapp.service.AddServiceImp.add(..))")
    public void LogMethodBefore(JoinPoint jp){
       LOGGER.info("Method called before " + jp.getSignature().getName());
    }
}
