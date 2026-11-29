package com.atlas.bank.infraestructure.config.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.aop.support.AopUtils;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LogExecutionAspect {

  @Around("@within(com.atlas.bank.domain.model.shared.annotations.LogExecution)")
  public Object logInvocation(ProceedingJoinPoint joinPoint) throws Throwable {
    String className = AopUtils.getTargetClass(joinPoint.getTarget()).getSimpleName();
    String methodName = joinPoint.getSignature().getName();

    log.info("Invocando {}.{}()", className, methodName);

    try {
      return joinPoint.proceed();
    } catch (Throwable ex) {
      log.error("Error en {}.{}()", className, methodName, ex);
      throw ex;
    }
  }
}
