package tn.esprit.autoloc.autolocapi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/** Active le tissage Spring AOP par proxies pour les beans du projet. */
@Configuration
@EnableAspectJAutoProxy
public class AopConfig {
}
