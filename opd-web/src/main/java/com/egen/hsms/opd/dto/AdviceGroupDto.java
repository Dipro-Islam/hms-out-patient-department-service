package com.egen.hsms.opd.dto;

import com.egen.hsms.opd.entity.ServiceUnit;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdviceGroupDto {

    private Long id;
    private String adviceGroupName;
    private ServiceUnit serviceUnit;
    private Integer defaultInd;
    private Integer status;

}
