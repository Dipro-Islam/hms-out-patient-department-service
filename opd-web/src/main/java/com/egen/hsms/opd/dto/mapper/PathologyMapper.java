package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.entity.PathologyItem;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class PathologyMapper {
    public PathologyItemDto pathologyItemDto(PathologyItem pathologyItem) {
        return new ModelMapper().map(pathologyItem, PathologyItemDto.class);
    }
}
