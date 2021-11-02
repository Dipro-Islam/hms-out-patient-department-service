package com.egen.hsms.common.mapper;

import com.egen.hsms.common.dto.LookupDto;
import com.egen.hsms.common.entity.Lookup;
import org.modelmapper.ModelMapper;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class SimpleConverter implements Converter<Lookup, LookupDto>{

	@Override
	public LookupDto convert(Lookup obj) {
		ModelMapper modelMapper = new ModelMapper();
		return modelMapper.map(obj, LookupDto.class);
	}

}
