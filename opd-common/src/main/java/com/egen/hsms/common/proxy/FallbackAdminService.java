package com.egen.hsms.common.proxy;

import org.springframework.stereotype.Component;

import com.egen.hsms.common.model.SharedResponse;
import com.egen.hsms.common.model.UserAttribute;

@Component
public class FallbackAdminService implements AdminServiceProxy{

	@Override
	public SharedResponse updateUserInof(UserAttribute userAttribute) {
		// TODO Auto-generated method stub
		return null;
	}
	

	

}
