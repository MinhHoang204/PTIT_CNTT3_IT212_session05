package ra.demo.bai4;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Before("execution(* com.example.service.*.*(..))")
    public void beforeMethodExecution(
            JoinPoint joinPoint) {

        log.info(
                "[START] Method: {}",
                joinPoint.getSignature().getName());
    }

    @After("execution(* com.example.service.*.*(..))")
    public void afterMethodExecution(
            JoinPoint joinPoint) {

        log.info(
                "[END] Method: {}",
                joinPoint.getSignature().getName());
    }
}