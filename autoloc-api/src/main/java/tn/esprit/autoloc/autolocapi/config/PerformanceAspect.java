package tn.esprit.autoloc.autolocapi.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Mesure le temps d'exécution des méthodes de service. */
@Aspect
@Component
public class PerformanceAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceAspect.class);
    private static final String SERVICE_METHODS =
            "execution(public * tn.esprit.autoloc.autolocapi.service..*(..))";
    private static final long SLOW_METHOD_THRESHOLD_MS = 1_000;

    @Around(SERVICE_METHODS)
    public Object measureServiceMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long startedAt = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            double elapsedMillis = (System.nanoTime() - startedAt) / 1_000_000.0;
            if (elapsedMillis > SLOW_METHOD_THRESHOLD_MS) {
                LOGGER.warn("[AOP][@Around] {} a dépassé {} ms : {} ms",
                        joinPoint.getSignature().toShortString(), SLOW_METHOD_THRESHOLD_MS, elapsedMillis);
            } else {
                LOGGER.info("[AOP][@Around] Durée de {} : {} ms",
                        joinPoint.getSignature().toShortString(), elapsedMillis);
            }
        }
    }
}
