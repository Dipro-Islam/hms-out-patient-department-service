package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class LookupMapDto {

    private Long id;
    private Long userId;
    private Long roomId;
    private String lookupMapDescription;
    private Integer serialNo;
    private Long lookupId;
    private Integer status;
    private RoomDto roomDto;

}
