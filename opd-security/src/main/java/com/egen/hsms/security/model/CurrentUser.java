package com.egen.hsms.security.model;

import java.util.List;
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
    private String serviceUnit;
    private String rooms;
    private List<String> roles;
    private List<String> groups;
    
	
}
