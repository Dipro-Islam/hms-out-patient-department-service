package com.egen.hsms.opd.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class BedSearchDTO {

    private String bedName;
    private Long wardId;
    private Long departmentId;
    private int page = 0;
    private int size = 10;
}
