package com.egen.hsms.opd.dto;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.opd.entity.Ward;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter
@Setter
@ToString
public class BedDTO {

    private Long id;
    private String bedUid;
    private String bedName;
    private Ward ward;
    private Department department;
    private Integer bedStatus;
    private Integer bedCategory;
    private Date selectedDateTime;
    private String remarks;
    private Integer status;

}
