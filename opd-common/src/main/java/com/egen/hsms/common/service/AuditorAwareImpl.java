package com.egen.hsms.common.service;

import java.util.Optional;

import org.keycloak.KeycloakPrincipal;
import org.keycloak.adapters.RefreshableKeycloakSecurityContext;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;

public class AuditorAwareImpl implements AuditorAware<String> {

    @SuppressWarnings("unchecked")
	@Override
    public Optional<String> getCurrentAuditor() {
       
        if(SecurityContextHolder.getContext().getAuthentication() !=null ){
			if(!(SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof String)) {
		        KeycloakPrincipal<RefreshableKeycloakSecurityContext> principal = (KeycloakPrincipal<RefreshableKeycloakSecurityContext>) SecurityContextHolder.getContext()
		                .getAuthentication().getPrincipal();
		        return Optional.of(principal.getKeycloakSecurityContext().getToken().getSubject());
			}
        }
        
      return Optional.of("unauthorized");
    }
        
}
