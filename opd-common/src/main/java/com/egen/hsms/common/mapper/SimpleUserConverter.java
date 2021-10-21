package com.egen.hsms.common.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;
import com.egen.hsms.common.dto.UserDto;
import com.egen.hsms.common.entity.User;

@Component
public class SimpleUserConverter implements Converter<User, UserDto>{

	@Override
	public UserDto convert(User obj) {
		ModelMapper modelMapper = new ModelMapper();
		return modelMapper.map(obj, UserDto.class);
	}

}
