package com.egen.hsms.common.proxy;

import java.util.Objects;

import org.keycloak.KeycloakPrincipal;
import org.keycloak.adapters.RefreshableKeycloakSecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import feign.RequestInterceptor;
import feign.RequestTemplate;

@Component
public class AuthInterceptor implements RequestInterceptor {
	

	@SuppressWarnings("unchecked")
	@Override
	public void apply(RequestTemplate template) {
		
		if (Objects.nonNull(SecurityContextHolder.getContext().getAuthentication())) {
			if (!(SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof String)) {
				KeycloakPrincipal<RefreshableKeycloakSecurityContext> principal = (KeycloakPrincipal<RefreshableKeycloakSecurityContext>) SecurityContextHolder
						.getContext().getAuthentication().getPrincipal();
				if (Objects.nonNull(principal)) {
					template.header("Authorization","Bearer " + principal.getKeycloakSecurityContext().getTokenString());
				}
			}
		}
		
	}

}
