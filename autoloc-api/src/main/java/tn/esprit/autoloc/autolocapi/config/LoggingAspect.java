package tn.esprit.autoloc.autolocapi.config;

import java.util.Arrays;
import java.util.stream.Collectors;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Journalise les appels des méthodes publiques de la couche service. */
@Aspect
@Component
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);
    private static final String SERVICE_METHODS =
            "execution(public * tn.esprit.autoloc.autolocapi.service..*(..))";

    @Before(SERVICE_METHODS)
    public void logBeforeServiceMethod(JoinPoint joinPoint) {
        LOGGER.info("[AOP][@Before] Appel de {} avec paramètres {}",
                joinPoint.getSignature().toShortString(), formatArguments(joinPoint.getArgs()));
    }

    @AfterReturning(SERVICE_METHODS)
    public void logSuccessfulServiceMethod(JoinPoint joinPoint) {
        LOGGER.info("[AOP][@AfterReturning] {} s'est terminée normalement",
                joinPoint.getSignature().toShortString());
    }

    @After(SERVICE_METHODS)
    public void logAfterServiceMethod(JoinPoint joinPoint) {
        LOGGER.info("[AOP][@After] Fin d'exécution de {}",
                joinPoint.getSignature().toShortString());
    }

    private String formatArguments(Object[] arguments) {
        return Arrays.stream(arguments)
                .map(this::formatArgument)
                .collect(Collectors.joining(", ", "[", "]"));
    }

    private String formatArgument(Object argument) {
        if (argument == null) {
            return "null";
        }
        if (argument instanceof Number || argument instanceof Boolean || argument instanceof Enum<?>) {
            return argument.getClass().getSimpleName() + "=" + argument;
        }

        // Les chaînes, entités et DTO peuvent contenir des données personnelles ou métier.
        return argument.getClass().getSimpleName() + "=<masqué>";
    }
}
