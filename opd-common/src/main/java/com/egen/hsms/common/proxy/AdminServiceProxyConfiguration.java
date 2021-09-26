package com.egen.hsms.common.proxy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdminServiceProxyConfiguration{

	@Bean
	AuthInterceptor authFeign() {
	    return new AuthInterceptor();
	}	
	

}
