package com.egen.hsms.common.proxy;

import java.util.Objects;

import org.keycloak.KeycloakPrincipal;
import org.keycloak.adapters.RefreshableKeycloakSecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import feign.RequestInterceptor;
import feign.RequestTemplate;

class AuthInterceptor implements RequestInterceptor {

	@SuppressWarnings("unchecked")
	@Override
	public void apply(RequestTemplate template) {
		KeycloakPrincipal<RefreshableKeycloakSecurityContext> principal = (KeycloakPrincipal<RefreshableKeycloakSecurityContext>) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		if(Objects.nonNull(principal)) {
			template.header("Authorization", "Bearer " +principal.getKeycloakSecurityContext().getTokenString());
		}
		
	}

}
