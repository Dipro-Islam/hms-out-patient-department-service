package co.egen.somch.opd.registrationapi;

import co.egen.somch.common.interceptor.AuthInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RegistrationServiceProxyConfiguration {

    @Bean
    AuthInterceptor authFeign() {
        return new AuthInterceptor();
    }

}
