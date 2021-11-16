package com.egen.hsms.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.keycloak.adapters.KeycloakConfigResolver;
import org.keycloak.adapters.KeycloakDeployment;
import org.keycloak.adapters.KeycloakDeploymentBuilder;
import org.keycloak.adapters.spi.HttpFacade;
import org.keycloak.representations.adapters.config.AdapterConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class KeycloakConfigProperties {

    @Bean
    public KeycloakConfigResolver fileKeycloakConfigResolver() {
        return  new KeycloakConfigResolver() {
            @SneakyThrows
            @Override
            public KeycloakDeployment resolve(HttpFacade.Request request) {
                // json  Files in resources  Under the folder
                ClassPathResource classPathResource = new ClassPathResource("keycloak.json");
                AdapterConfig adapterConfig = new ObjectMapper().readValue(classPathResource.getInputStream(), AdapterConfig.class);
                return KeycloakDeploymentBuilder.build(adapterConfig);
            }
        };
    }
}
