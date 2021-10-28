package com.egen.hsms.opd.dto;

import com.egen.hsms.opd.entity.AdviceGroup;
import com.egen.hsms.opd.entity.PrescriptionLookupList;
import com.egen.hsms.opd.entity.ServiceUnit;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdviceSetupDto {

    private Long id;
    private AdviceGroup adviceGroup;
    private PrescriptionLookupList prescriptionLookupList;
    private ServiceUnit serviceUnit;
    private Integer status;

}
