package com.egen.hsms.security.model;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.keycloak.KeycloakPrincipal;
import org.keycloak.adapters.RefreshableKeycloakSecurityContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.context.WebApplicationContext;

@Configuration
public class CurrentUserProvider {
	
    @SuppressWarnings("unchecked")
    @Bean
    @Scope(value = WebApplicationContext.SCOPE_REQUEST)
    public CurrentUser getCurrentUser() {
    	if(SecurityContextHolder.getContext().getAuthentication() !=null ){
			if(!(SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof String)) {
		    	CurrentUser currentUser = new CurrentUser();
		        KeycloakPrincipal<RefreshableKeycloakSecurityContext> principal = (KeycloakPrincipal<RefreshableKeycloakSecurityContext>) SecurityContextHolder.getContext()
		                .getAuthentication().getPrincipal();
		
		        String userId = principal.getKeycloakSecurityContext().getToken().getSubject();
		        String username = principal.toString();
		        String email = principal.getKeycloakSecurityContext().getToken().getEmail();
		        Collection<SimpleGrantedAuthority> authorities = (Collection<SimpleGrantedAuthority>) SecurityContextHolder.getContext().getAuthentication().getAuthorities();
		
		        currentUser.setUserId(userId);
		        currentUser.setUsername(username);
		        currentUser.setEmail(email);
		        currentUser.setRoles(authorities.stream().map(SimpleGrantedAuthority::getAuthority).collect(Collectors.toSet()));
		        Map<String, Object> otherClaims = principal.getKeycloakSecurityContext().getToken().getOtherClaims();
		        currentUser.setGroups(new HashSet<String>(Arrays.asList("USER")));
		        if (otherClaims.containsKey("serviceUnit")) {
		        	List<String> departments =  (List<String>) otherClaims.get("serviceUnit");
		        	currentUser.setServiceUnit(departments.size()>0? new HashSet<String>(Arrays.asList(departments.get(0).split(","))) : null);
		        }
		        
		        if (otherClaims.containsKey("rooms")) {
		        	List<String> rooms = (List<String>) otherClaims.get("rooms");
		        	currentUser.setRooms(rooms.size() >0 ? new HashSet<String>(Arrays.asList(rooms.get(0).split(","))) : null);
		        }
		        
		        if (otherClaims.containsKey("groups")) {
		        	List<String> groups =  (List<String>) otherClaims.get("groups");
		        	currentUser.setGroups(groups.stream().map(obj->obj.replace("/", "")).collect(Collectors.toSet()));
		        }
		        
		       return  currentUser;
			}
    	}
    	return null;
        
    }
    
    
}