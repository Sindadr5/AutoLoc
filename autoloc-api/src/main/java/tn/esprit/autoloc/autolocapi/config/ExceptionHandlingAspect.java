package tn.esprit.autoloc.autolocapi.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Signale les exceptions émises par les méthodes de service sans les intercepter. */
@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExceptionHandlingAspect.class);
    private static final String SERVICE_METHODS =
            "execution(public * tn.esprit.autoloc.autolocapi.service..*(..))";

    @AfterThrowing(pointcut = SERVICE_METHODS, throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, Throwable exception) {
        // Le message de l'exception peut contenir des données client; le type suffit pour la trace AOP.
        LOGGER.error("[AOP][@AfterThrowing] Échec de {} : {}",
                joinPoint.getSignature().toShortString(), exception.getClass().getSimpleName());
    }
}
