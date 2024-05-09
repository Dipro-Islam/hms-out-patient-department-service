package co.egen.somch.opd.support;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Calendar;

@Aspect
@Component
@Slf4j
public class LogAspect {
  @Before("execution(* co.egen.somch.opd.controller..*.*(..))")
  public void executionTimeLogBefore(JoinPoint jp) {
    String methodName = jp.getSignature().getName();
    log.info("{}-> start: start time before method : {}", methodName, Calendar.getInstance().get(Calendar.MILLISECOND));
    log.info("{}-> start: currently used memory : {}", methodName, (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024);
  }

  @After("execution(* co.egen.somch.opd.controller..*.*(..))")
  public void executionTimeLogAfter(JoinPoint jp) {
    String methodName = jp.getSignature().getName();
    log.info("{}-> end: end time after method : {}", methodName, Calendar.getInstance().get(Calendar.MILLISECOND));
    log.info("{}-> end: currently used memory: {}", methodName, (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024);
  }
}
