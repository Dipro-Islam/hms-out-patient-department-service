package com.egen.hsms.opd.dto;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.opd.entity.AdviceGroup;
import com.egen.hsms.opd.entity.PrescriptionLookupList;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdviceSetupDto {

    private Long id;
    private AdviceGroup adviceGroup;
    private PrescriptionLookupList prescriptionLookupList;
    private Department department;
    private Integer status;

}
