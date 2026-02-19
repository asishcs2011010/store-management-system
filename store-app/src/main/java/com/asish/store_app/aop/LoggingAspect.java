package com.asish.store_app.aop;

import com.asish.store_app.annotations.LogExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Around("@annotation(logExecutionTime)")
    public Object logAndTime(
            ProceedingJoinPoint pjp,
            LogExecutionTime logExecutionTime
    ) throws Throwable {

        // -------- BEFORE --------
        log.info("[START] {}", pjp.getSignature());
        log.debug("[ARGS] {}", Arrays.toString(pjp.getArgs()));

        long start = System.currentTimeMillis();

        try {
            Object result = pjp.proceed();

            long timeTaken = System.currentTimeMillis() - start;

            // -------- AFTER SUCCESS --------
            log.info(
                    "[SUCCESS] {} | Time: {} ms",
                    pjp.getSignature(),
                    timeTaken
            );
            return result;

        } catch (Throwable e) {
            long timeTaken = System.currentTimeMillis() - start;

            // -------- AFTER ERROR --------
            log.error(
                    "[ERROR] {} | Time: {} ms | Message: {}",
                    pjp.getSignature(),
                    timeTaken,
                    e.getMessage(),
                    e
            );
            throw e;
        }
    }
}
