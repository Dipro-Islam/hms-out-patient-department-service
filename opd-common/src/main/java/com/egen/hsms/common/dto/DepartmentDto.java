package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
public class DepartmentDto {

    private Long id;
    @NotEmpty
    private String departmentUid;
    private Long departmentParentId;
    @NotEmpty
    private String departmentName;
    private String reportHeader;
    private Integer suHod;
    private Integer clinicalSuInd;
    private Integer medStoreInd;
    private Integer radiologyInd;
    private Integer pathologyInd;
    private Integer ipdInd;
    private Integer otInd;
    private Integer dentalInd;
    private Integer eyeInd;
    private Integer invStoreInd;
    private Integer defaultInd;
    private Integer cashPointInd;
    private Integer status;

}
