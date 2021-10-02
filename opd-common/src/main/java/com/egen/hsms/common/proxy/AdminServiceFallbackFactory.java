package com.egen.hsms.common.proxy;

import org.springframework.stereotype.Component;

import com.egen.hsms.common.model.SharedResponse;
import com.egen.hsms.common.model.UserAttribute;

import feign.hystrix.FallbackFactory;

@Component
public class AdminServiceFallbackFactory implements FallbackFactory<AdminServiceProxy> {
	
	@Override
	public AdminServiceProxy create(Throwable cause) {
		return new AdminServiceProxy() {
			@Override
			public SharedResponse updateUserInof(UserAttribute userAttribute) {
				return SharedResponse.INTERNAL_SERVER_ERROR.setMessage(cause.getMessage());
			}
		};
	}
	
}

