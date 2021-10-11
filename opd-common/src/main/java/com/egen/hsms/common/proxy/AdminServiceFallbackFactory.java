package com.egen.hsms.common.proxy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.model.UserAttribute;

import feign.hystrix.FallbackFactory;

@Component
public class AdminServiceFallbackFactory implements FallbackFactory<AdminServiceProxy> {
	
	@Autowired
	private ApiResponseEntityFactory responseFactory;
	
	@Override
	public AdminServiceProxy create(Throwable cause) {
		return new AdminServiceProxy() {
			@Override
			public ResponseEntity<Object> updateUserInof(UserAttribute userAttribute) {
				return responseFactory.errorResponse("Admin-service ERROR", new Exception(cause));
			}
		};
	}
	
}

