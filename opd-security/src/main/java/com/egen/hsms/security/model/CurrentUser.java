package com.egen.hsms.security.model;

import java.util.List;
import java.util.Set;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class CurrentUser {

	private String userId;
    private String username;
    private String email;
    private Set<String> serviceUnit;
    private Set<String> rooms;
    private Set<String> roles;
    private Set<String> groups;
    
	
}
