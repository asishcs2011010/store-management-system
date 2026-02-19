package com.asish.store_app.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogExceptionAspect {

    private static final Logger log =
            LoggerFactory.getLogger(LogExceptionAspect.class);

    @AfterThrowing(
            pointcut = "execution(* com.asish.store_app.service..*(..))",
            throwing = "e"
    )
    public void logException(JoinPoint joinPoint, Throwable e) {

        log.error(
                "Exception in method: {} | Message: {}",
                joinPoint.getSignature(),
                e.getMessage(),
                e   // prints full stack trace
        );
    }
}
