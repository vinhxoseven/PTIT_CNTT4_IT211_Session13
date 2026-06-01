package re.exam.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* re.exam.t.controller.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        log.info("[AOP-BEFORE] Method: {} | Args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "execution(* re.exam.service.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("[AOP-AFTER] Method: {} | Result: {}",
                joinPoint.getSignature().getName(), result);
    }

    @Around("execution(* re.exam.controller.*.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long duration = System.currentTimeMillis() - start;
        log.info("[AOP-AROUND] Method: {} | Time: {} ms",
                joinPoint.getSignature().getName(), duration);
        return result;
    }
}

