package com.egen.hsms.common.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResponse {
	
	private boolean success;
    private String message;
    
	public ApiResponse(boolean success, String message) {
		super();
		this.success = success;
		this.message = message;
	}

}
