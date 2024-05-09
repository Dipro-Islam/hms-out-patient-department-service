package co.egen.somch.opd.support;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LogAspect {
  @Around("execution(* co.egen.somch.opd.controller..*.*(..))")
  public Object executionTime(ProceedingJoinPoint point) throws Throwable {
    long startTime = System.currentTimeMillis();
    log.info("Class Name: {}-> Method Name: {}-> in start time currently used memory : {} ms", point.getSignature().getDeclaringTypeName(), point.getSignature().getName(), (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024);
    Object object = point.proceed();
    long endTime = System.currentTimeMillis();
    log.info("Class Name: {}-> Method Name: {}-> Time taken for Execution is : {} ms", point.getSignature().getDeclaringTypeName(), point.getSignature().getName(), endTime - startTime);
    log.info("Class Name: {}-> Method Name: {}-> in end time currently used memory : {} ms", point.getSignature().getDeclaringTypeName(), point.getSignature().getName(), (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024);
    return object;
  }
}
