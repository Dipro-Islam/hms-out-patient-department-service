package com.egen.hsms.common.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import com.egen.hsms.common.model.UserAttribute;

@FeignClient(value = "admin-service", fallbackFactory  = AdminServiceFallbackFactory.class,configuration = AdminServiceProxyConfiguration.class)
public interface AdminServiceProxy {
	
	@PutMapping("/v1/admin/user-attr")
	public ResponseEntity<Object> updateUserInof(UserAttribute userAttribute);

}
